package com.google.android.gms.internal.measurement;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes14.dex */
final class zzkb extends SSLSocketFactory {
    private final SSLSocketFactory zzari;

    public zzkb() {
        this(HttpsURLConnection.getDefaultSSLSocketFactory());
    }

    private final SSLSocket zza(SSLSocket sSLSocket) {
        return new zzkc(this, sSLSocket);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        return zza((SSLSocket) this.zzari.createSocket());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.zzari.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.zzari.getSupportedCipherSuites();
    }

    private zzkb(SSLSocketFactory sSLSocketFactory) {
        this.zzari = sSLSocketFactory;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i16) {
        return zza((SSLSocket) this.zzari.createSocket(str, i16));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i16, InetAddress inetAddress, int i17) {
        return zza((SSLSocket) this.zzari.createSocket(str, i16, inetAddress, i17));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i16) {
        return zza((SSLSocket) this.zzari.createSocket(inetAddress, i16));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i16, InetAddress inetAddress2, int i17) {
        return zza((SSLSocket) this.zzari.createSocket(inetAddress, i16, inetAddress2, i17));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i16, boolean z16) {
        return zza((SSLSocket) this.zzari.createSocket(socket, str, i16, z16));
    }
}
