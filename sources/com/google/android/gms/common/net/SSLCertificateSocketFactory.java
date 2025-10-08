package com.google.android.gms.common.net;

import android.content.Context;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.security.PrivateKey;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* loaded from: classes14.dex */
public class SSLCertificateSocketFactory extends SSLSocketFactory {
    private static final TrustManager[] zzvf = {new zza()};
    private final Context mContext;
    private SSLSocketFactory zzvg = null;
    private SSLSocketFactory zzvh = null;
    private TrustManager[] zzvi = null;
    private KeyManager[] zzvj = null;
    private byte[] zzvk = null;
    private byte[] zzvl = null;
    private PrivateKey zzvm = null;
    private final int zzvn;
    private final boolean zzvo;
    private final boolean zzvp;
    private final String zzvq;

    private SSLCertificateSocketFactory(Context context, int i16, boolean z16, boolean z17, String str) {
        this.mContext = context.getApplicationContext();
        this.zzvn = i16;
        this.zzvo = z16;
        this.zzvp = z17;
        this.zzvq = str;
    }

    public static SocketFactory getDefault(Context context, int i16) {
        return new SSLCertificateSocketFactory(context, i16, false, true, null);
    }

    public static SSLSocketFactory getDefaultWithCacheDir(int i16, Context context, String str) {
        return new SSLCertificateSocketFactory(context, i16, true, true, str);
    }

    public static SSLSocketFactory getDefaultWithSessionCache(int i16, Context context) {
        return new SSLCertificateSocketFactory(context, i16, true, true, null);
    }

    public static SSLSocketFactory getInsecure(Context context, int i16, boolean z16) {
        return new SSLCertificateSocketFactory(context, i16, z16, false, null);
    }

    public static void verifyHostname(Socket socket, String str) throws IOException {
        if (!(socket instanceof SSLSocket)) {
            throw new IllegalArgumentException("Attempt to verify non-SSL socket");
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        sSLSocket.startHandshake();
        SSLSession session = sSLSocket.getSession();
        if (session == null) {
            throw new SSLException("Cannot verify SSL socket without session");
        }
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, session)) {
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new SSLPeerUnverifiedException(strValueOf.length() != 0 ? "Cannot verify hostname: ".concat(strValueOf) : new String("Cannot verify hostname: "));
    }

    private static void zza(Socket socket, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (socket != null) {
            try {
                socket.getClass().getMethod("setHandshakeTimeout", Integer.TYPE).invoke(socket, Integer.valueOf(i16));
            } catch (IllegalAccessException e16) {
                e = e16;
                String strValueOf = String.valueOf(socket.getClass());
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 45);
                sb6.append(strValueOf);
                sb6.append(" does not implement setSocketHandshakeTimeout");
                throw new IllegalArgumentException(sb6.toString(), e);
            } catch (NoSuchMethodException e17) {
                e = e17;
                String strValueOf2 = String.valueOf(socket.getClass());
                StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 45);
                sb62.append(strValueOf2);
                sb62.append(" does not implement setSocketHandshakeTimeout");
                throw new IllegalArgumentException(sb62.toString(), e);
            } catch (InvocationTargetException e18) {
                Throwable cause = e18.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                String strValueOf3 = String.valueOf(socket.getClass());
                StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 46);
                sb7.append("Failed to invoke setSocketHandshakeTimeout on ");
                sb7.append(strValueOf3);
                throw new RuntimeException(sb7.toString(), e18);
            }
        }
    }

    private static void zzb(Socket socket, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (socket != null) {
            try {
                socket.getClass().getMethod("setAlpnProtocols", byte[].class).invoke(socket, bArr);
            } catch (IllegalAccessException e16) {
                e = e16;
                String strValueOf = String.valueOf(socket.getClass());
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 36);
                sb6.append(strValueOf);
                sb6.append(" does not implement setAlpnProtocols");
                throw new IllegalArgumentException(sb6.toString(), e);
            } catch (NoSuchMethodException e17) {
                e = e17;
                String strValueOf2 = String.valueOf(socket.getClass());
                StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 36);
                sb62.append(strValueOf2);
                sb62.append(" does not implement setAlpnProtocols");
                throw new IllegalArgumentException(sb62.toString(), e);
            } catch (InvocationTargetException e18) {
                Throwable cause = e18.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                String strValueOf3 = String.valueOf(socket.getClass());
                StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 37);
                sb7.append("Failed to invoke setAlpnProtocols on ");
                sb7.append(strValueOf3);
                throw new RuntimeException(sb7.toString(), e18);
            }
        }
    }

    private final synchronized SSLSocketFactory zzcx() {
        SSLSocketFactory sSLSocketFactoryMakeSocketFactory;
        if (!this.zzvp) {
            if (this.zzvg == null) {
                this.zzvg = SocketFactoryCreator.getInstance().makeSocketFactory(this.mContext, this.zzvj, zzvf, this.zzvo);
            }
            return this.zzvg;
        }
        if (this.zzvq != null) {
            if (this.zzvh == null) {
                sSLSocketFactoryMakeSocketFactory = SocketFactoryCreator.getInstance().makeSocketFactoryWithCacheDir(this.mContext, this.zzvj, this.zzvi, this.zzvq);
                this.zzvh = sSLSocketFactoryMakeSocketFactory;
            }
        } else if (this.zzvh == null) {
            sSLSocketFactoryMakeSocketFactory = SocketFactoryCreator.getInstance().makeSocketFactory(this.mContext, this.zzvj, this.zzvi, this.zzvo);
            this.zzvh = sSLSocketFactoryMakeSocketFactory;
        }
        return this.zzvh;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket();
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        return socketCreateSocket;
    }

    public byte[] getAlpnSelectedProtocol(Socket socket) {
        try {
            return (byte[]) socket.getClass().getMethod("getAlpnSelectedProtocol", new Class[0]).invoke(socket, new Object[0]);
        } catch (IllegalAccessException e16) {
            e = e16;
            String strValueOf = String.valueOf(socket.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 43);
            sb6.append(strValueOf);
            sb6.append(" does not implement getAlpnSelectedProtocol");
            throw new IllegalArgumentException(sb6.toString(), e);
        } catch (NoSuchMethodException e17) {
            e = e17;
            String strValueOf2 = String.valueOf(socket.getClass());
            StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 43);
            sb62.append(strValueOf2);
            sb62.append(" does not implement getAlpnSelectedProtocol");
            throw new IllegalArgumentException(sb62.toString(), e);
        } catch (InvocationTargetException e18) {
            Throwable cause = e18.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            String strValueOf3 = String.valueOf(socket.getClass());
            StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 44);
            sb7.append("Failed to invoke getAlpnSelectedProtocol on ");
            sb7.append(strValueOf3);
            throw new RuntimeException(sb7.toString(), e18);
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return zzcx().getDefaultCipherSuites();
    }

    public byte[] getNpnSelectedProtocol(Socket socket) {
        try {
            return (byte[]) socket.getClass().getMethod("getNpnSelectedProtocol", new Class[0]).invoke(socket, new Object[0]);
        } catch (IllegalAccessException e16) {
            e = e16;
            String strValueOf = String.valueOf(socket.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 42);
            sb6.append(strValueOf);
            sb6.append(" does not implement getNpnSelectedProtocol");
            throw new IllegalArgumentException(sb6.toString(), e);
        } catch (NoSuchMethodException e17) {
            e = e17;
            String strValueOf2 = String.valueOf(socket.getClass());
            StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 42);
            sb62.append(strValueOf2);
            sb62.append(" does not implement getNpnSelectedProtocol");
            throw new IllegalArgumentException(sb62.toString(), e);
        } catch (InvocationTargetException e18) {
            Throwable cause = e18.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            String strValueOf3 = String.valueOf(socket.getClass());
            StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 43);
            sb7.append("Failed to invoke getNpnSelectedProtocol on ");
            sb7.append(strValueOf3);
            throw new RuntimeException(sb7.toString(), e18);
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return zzcx().getSupportedCipherSuites();
    }

    public void setAlpnProtocols(byte[][] bArr) {
        this.zzvl = zza(bArr);
    }

    public void setChannelIdPrivateKey(PrivateKey privateKey) {
        this.zzvm = privateKey;
    }

    public void setHostname(Socket socket, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            socket.getClass().getMethod("setHostname", String.class).invoke(socket, str);
        } catch (IllegalAccessException e16) {
            e = e16;
            String strValueOf = String.valueOf(socket.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 31);
            sb6.append(strValueOf);
            sb6.append(" does not implement setHostname");
            throw new IllegalArgumentException(sb6.toString(), e);
        } catch (NoSuchMethodException e17) {
            e = e17;
            String strValueOf2 = String.valueOf(socket.getClass());
            StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 31);
            sb62.append(strValueOf2);
            sb62.append(" does not implement setHostname");
            throw new IllegalArgumentException(sb62.toString(), e);
        } catch (InvocationTargetException e18) {
            Throwable cause = e18.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            String strValueOf3 = String.valueOf(socket.getClass());
            StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 32);
            sb7.append("Failed to invoke setHostname on ");
            sb7.append(strValueOf3);
            throw new RuntimeException(sb7.toString(), e18);
        }
    }

    public void setKeyManagers(KeyManager[] keyManagerArr) {
        this.zzvj = keyManagerArr;
        this.zzvh = null;
        this.zzvg = null;
    }

    public void setNpnProtocols(byte[][] bArr) {
        this.zzvk = zza(bArr);
    }

    public void setSoWriteTimeout(Socket socket, int i16) throws IllegalAccessException, SocketException, IllegalArgumentException, InvocationTargetException {
        try {
            socket.getClass().getMethod("setSoWriteTimeout", Integer.TYPE).invoke(socket, Integer.valueOf(i16));
        } catch (IllegalAccessException e16) {
            e = e16;
            String strValueOf = String.valueOf(socket.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 37);
            sb6.append(strValueOf);
            sb6.append(" does not implement setSoWriteTimeout");
            throw new IllegalArgumentException(sb6.toString(), e);
        } catch (NoSuchMethodException e17) {
            e = e17;
            String strValueOf2 = String.valueOf(socket.getClass());
            StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 37);
            sb62.append(strValueOf2);
            sb62.append(" does not implement setSoWriteTimeout");
            throw new IllegalArgumentException(sb62.toString(), e);
        } catch (InvocationTargetException e18) {
            Throwable cause = e18.getCause();
            if (cause instanceof SocketException) {
                throw ((SocketException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            String strValueOf3 = String.valueOf(socket.getClass());
            StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 38);
            sb7.append("Failed to invoke setSoWriteTimeout on ");
            sb7.append(strValueOf3);
            throw new RuntimeException(sb7.toString(), e18);
        }
    }

    public void setTrustManagers(TrustManager[] trustManagerArr) {
        this.zzvi = trustManagerArr;
        this.zzvh = null;
    }

    public void setUseSessionTickets(Socket socket, boolean z16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            socket.getClass().getMethod("setUseSessionTickets", Boolean.TYPE).invoke(socket, Boolean.valueOf(z16));
        } catch (IllegalAccessException e16) {
            e = e16;
            String strValueOf = String.valueOf(socket.getClass());
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 40);
            sb6.append(strValueOf);
            sb6.append(" does not implement setUseSessionTickets");
            throw new IllegalArgumentException(sb6.toString(), e);
        } catch (NoSuchMethodException e17) {
            e = e17;
            String strValueOf2 = String.valueOf(socket.getClass());
            StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 40);
            sb62.append(strValueOf2);
            sb62.append(" does not implement setUseSessionTickets");
            throw new IllegalArgumentException(sb62.toString(), e);
        } catch (InvocationTargetException e18) {
            Throwable cause = e18.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            String strValueOf3 = String.valueOf(socket.getClass());
            StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 41);
            sb7.append("Failed to invoke setUseSessionTickets on ");
            sb7.append(strValueOf3);
            throw new RuntimeException(sb7.toString(), e18);
        }
    }

    private static void zza(Socket socket, PrivateKey privateKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (socket != null) {
            try {
                socket.getClass().getMethod("setChannelIdPrivateKey", PrivateKey.class).invoke(socket, privateKey);
            } catch (IllegalAccessException e16) {
                e = e16;
                String strValueOf = String.valueOf(socket.getClass());
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 42);
                sb6.append(strValueOf);
                sb6.append(" does not implement setChannelIdPrivateKey");
                throw new IllegalArgumentException(sb6.toString(), e);
            } catch (NoSuchMethodException e17) {
                e = e17;
                String strValueOf2 = String.valueOf(socket.getClass());
                StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 42);
                sb62.append(strValueOf2);
                sb62.append(" does not implement setChannelIdPrivateKey");
                throw new IllegalArgumentException(sb62.toString(), e);
            } catch (InvocationTargetException e18) {
                Throwable cause = e18.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                String strValueOf3 = String.valueOf(socket.getClass());
                StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 43);
                sb7.append("Failed to invoke setChannelIdPrivateKey on ");
                sb7.append(strValueOf3);
                throw new RuntimeException(sb7.toString(), e18);
            }
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket(str, i16);
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        if (this.zzvp) {
            verifyHostname(socketCreateSocket, str);
        }
        return socketCreateSocket;
    }

    private static void zza(Socket socket, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (socket != null) {
            try {
                socket.getClass().getMethod("setNpnProtocols", byte[].class).invoke(socket, bArr);
            } catch (IllegalAccessException e16) {
                e = e16;
                String strValueOf = String.valueOf(socket.getClass());
                StringBuilder sb6 = new StringBuilder(strValueOf.length() + 35);
                sb6.append(strValueOf);
                sb6.append(" does not implement setNpnProtocols");
                throw new IllegalArgumentException(sb6.toString(), e);
            } catch (NoSuchMethodException e17) {
                e = e17;
                String strValueOf2 = String.valueOf(socket.getClass());
                StringBuilder sb62 = new StringBuilder(strValueOf2.length() + 35);
                sb62.append(strValueOf2);
                sb62.append(" does not implement setNpnProtocols");
                throw new IllegalArgumentException(sb62.toString(), e);
            } catch (InvocationTargetException e18) {
                Throwable cause = e18.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                String strValueOf3 = String.valueOf(socket.getClass());
                StringBuilder sb7 = new StringBuilder(strValueOf3.length() + 36);
                sb7.append("Failed to invoke setNpnProtocols on ");
                sb7.append(strValueOf3);
                throw new RuntimeException(sb7.toString(), e18);
            }
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i16, InetAddress inetAddress, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket(str, i16, inetAddress, i17);
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        if (this.zzvp) {
            verifyHostname(socketCreateSocket, str);
        }
        return socketCreateSocket;
    }

    private static byte[] zza(byte[]... bArr) {
        if (bArr.length == 0) {
            throw new IllegalArgumentException("items.length == 0");
        }
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (bArr2.length == 0 || bArr2.length > 255) {
                int length2 = bArr2.length;
                StringBuilder sb6 = new StringBuilder(44);
                sb6.append("s.length == 0 || s.length > 255: ");
                sb6.append(length2);
                throw new IllegalArgumentException(sb6.toString());
            }
            length += bArr2.length + 1;
        }
        byte[] bArr3 = new byte[length];
        int length3 = bArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length3) {
            byte[] bArr4 = bArr[i16];
            int i18 = i17 + 1;
            bArr3[i17] = (byte) bArr4.length;
            int length4 = bArr4.length;
            int i19 = 0;
            while (i19 < length4) {
                bArr3[i18] = bArr4[i19];
                i19++;
                i18++;
            }
            i16++;
            i17 = i18;
        }
        return bArr3;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket(inetAddress, i16);
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i16, InetAddress inetAddress2, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket(inetAddress, i16, inetAddress2, i17);
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i16, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Socket socketCreateSocket = zzcx().createSocket(socket, str, i16, z16);
        zza(socketCreateSocket, this.zzvk);
        zzb(socketCreateSocket, this.zzvl);
        zza(socketCreateSocket, this.zzvn);
        zza(socketCreateSocket, this.zzvm);
        if (this.zzvp) {
            verifyHostname(socketCreateSocket, str);
        }
        return socketCreateSocket;
    }
}
