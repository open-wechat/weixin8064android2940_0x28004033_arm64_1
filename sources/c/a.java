package c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import g.b;
import hb5.j;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kb5.f;
import l.n;
import l.o;
import l.p;
import l.t;
import l.u;
import l.w;
import mb5.c;
import s.m;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a */
    public static boolean f18844a;

    /* renamed from: b */
    public static boolean f18845b;

    /* renamed from: c */
    public static String f18846c;

    public static String a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                byte[] bArrB = m.b(str);
                if (bArrB.length < 16) {
                    return "";
                }
                byte[] bArr = new byte[16];
                System.arraycopy(bArrB, 0, bArr, 0, 16);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                int length = bArrB.length - 16;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArrB, 16, bArr2, 0, length);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(2, r(str2), ivParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(bArr2);
                return bArrDoFinal == null ? "" : new String(bArrDoFinal, Charset.forName(ProtocolPackage.ServerEncoding));
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static String b(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("bizId".concat(" can not be empty"));
        }
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("token".concat(" can not be empty"));
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return String.format(Locale.US, str4, str, j.f260490b.f260484r, str2, str3);
    }

    public static String c(String str, String str2, String str3, boolean z16) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("bizId".concat(" can not be empty"));
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return String.format(Locale.US, str3, str, z16 ? "" : j.f260490b.f260484r, str2);
    }

    public static String d(Collection collection) {
        StringBuilder sb6 = new StringBuilder("[");
        if (!(collection == null || collection.isEmpty())) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                sb6.append(next == null ? "null" : next.toString());
                sb6.append(", ");
            }
            sb6.setLength(sb6.length() - 2);
        }
        sb6.append(']');
        return sb6.toString();
    }

    public static String e(String[] strArr, String str) {
        if (m(strArr) || TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str2 : strArr) {
            sb6.append(str2);
            sb6.append(str);
        }
        if (sb6.length() > 0) {
            sb6.setLength(sb6.length() - 1);
        }
        return sb6.toString();
    }

    public static f f(byte[] bArr) throws Throwable {
        Throwable th6;
        ObjectInputStream objectInputStream;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        ByteArrayInputStream byteArrayInputStream3 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                } catch (IOException unused) {
                    objectInputStream = null;
                } catch (ClassNotFoundException unused2) {
                    objectInputStream = null;
                } catch (Throwable th7) {
                    byteArrayInputStream2 = byteArrayInputStream;
                    th6 = th7;
                    objectInputStream = null;
                }
            } catch (IOException unused3) {
                objectInputStream = null;
                byteArrayInputStream = null;
            } catch (ClassNotFoundException unused4) {
                objectInputStream = null;
                byteArrayInputStream = null;
            } catch (Throwable th8) {
                th6 = th8;
                objectInputStream = null;
            }
            try {
                f fVar = (f) objectInputStream.readObject();
                try {
                    byteArrayInputStream.close();
                    objectInputStream.close();
                } catch (IOException unused5) {
                }
                return fVar;
            } catch (IOException unused6) {
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                return null;
            } catch (ClassNotFoundException unused7) {
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                return null;
            } catch (Throwable th9) {
                byteArrayInputStream2 = byteArrayInputStream;
                th6 = th9;
                byteArrayInputStream3 = byteArrayInputStream2;
                if (byteArrayInputStream3 != null) {
                    try {
                        byteArrayInputStream3.close();
                    } catch (IOException unused8) {
                        throw th6;
                    }
                }
                if (objectInputStream == null) {
                    throw th6;
                }
                objectInputStream.close();
                throw th6;
            }
        } catch (IOException unused9) {
            return null;
        }
    }

    public static void g(Closeable closeable) throws IOException {
        if (closeable != null) {
            b.b("Close %s", closeable);
            try {
                closeable.close();
            } catch (IOException e16) {
                b.c("exception: %s", e16);
            }
        }
    }

    public static void h(n nVar, t tVar, boolean z16) {
        if (nVar == null) {
            throw new IllegalArgumentException("session".concat(" can not be null"));
        }
        if (tVar == null) {
            throw new IllegalArgumentException("lookupContext".concat(" can not be null"));
        }
        b.b("prepareNonBlockLookupTask call, forRetry:%b", Boolean.valueOf(z16));
        if (!((s.a) ((s.b) nVar).f351236n).a()) {
            if (z16) {
                return;
            }
            tVar.g().add(nVar);
            return;
        }
        b.b("prepareNonBlockLookupTask start receive", new Object[0]);
        c cVar = (c) nVar;
        String[] strArrA = cVar.a();
        mb5.a aVar = cVar.f303814e;
        if (aVar.d() || aVar.f309753e) {
            if (!z16) {
                tVar.g().remove(nVar);
            }
            Set setF = tVar.f();
            p pVar = cVar.f303812c;
            setF.remove(pVar);
            j(tVar, pVar, aVar, strArrA);
        }
    }

    public static void i(p pVar, t tVar) {
        if (pVar == null) {
            throw new IllegalArgumentException("dns".concat(" can not be null"));
        }
        u uVar = new u(tVar, pVar);
        if ("Local".equals(pVar.a().f294780a)) {
            tVar.j().b(uVar, false);
        } else {
            tVar.j().b(uVar, true);
        }
    }

    public static void j(t tVar, p pVar, o oVar, String[] strArr) {
        Set setF = tVar.f();
        List listG = tVar.g();
        CountDownLatch countDownLatch = tVar.f294800f;
        if (countDownLatch == null) {
            throw new IllegalStateException("mCountDownLatch".concat(" is not initialized yet"));
        }
        if (oVar.d() && !m(strArr)) {
            ((v.b) tVar.h()).c(pVar, strArr);
            if (!"Local".equals(pVar.a().f294780a)) {
                countDownLatch.countDown();
            }
        }
        if (setF.isEmpty() && listG.isEmpty() && countDownLatch.getCount() > 0) {
            countDownLatch.countDown();
        }
        tVar.i().b(pVar, oVar);
    }

    public static boolean k(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x007f -> B:117:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean l(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c.a.l(java.lang.String):boolean");
    }

    public static boolean m(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    public static byte[] n(f fVar) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (IOException unused) {
                objectOutputStream = null;
            } catch (Throwable th6) {
                th = th6;
                objectOutputStream = null;
            }
            try {
                objectOutputStream.writeObject(fVar);
                objectOutputStream.flush();
                try {
                    byteArrayOutputStream.close();
                    objectOutputStream.close();
                } catch (IOException unused2) {
                }
            } catch (IOException unused3) {
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException unused4) {
                        byteArrayOutputStream = byteArrayOutputStream2;
                        return byteArrayOutputStream.toByteArray();
                    }
                }
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
                byteArrayOutputStream = byteArrayOutputStream2;
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th7) {
                th = th7;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException unused5) {
                        throw th;
                    }
                }
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
                throw th;
            }
        } catch (IOException unused6) {
            objectOutputStream = null;
        } catch (Throwable th8) {
            th = th8;
            objectOutputStream = null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String[] o(String[] strArr, w wVar) {
        String str = wVar.f294834o;
        if (strArr.length <= 0 || str.equals(wVar.f294821b) || str.split(",").length != 1) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            arrayList.add(str + ":" + str2);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int p(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return 0;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                }
                return 0;
            }
            if (type != 1) {
                return type != 9 ? 0 : 5;
            }
            return 4;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String q(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                byte[] bArrB = m.b(str);
                SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(ProtocolPackage.ServerEncoding), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(2, secretKeySpec);
                byte[] bArrDoFinal = cipher.doFinal(bArrB);
                return bArrDoFinal == null ? "" : new String(bArrDoFinal, Charset.forName(ProtocolPackage.ServerEncoding));
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static SecretKeySpec r(String str) {
        int length = str.length();
        if (length < 16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            for (int i16 = 0; i16 < 16 - length; i16++) {
                sb6.append("0");
            }
            str = sb6.toString();
        }
        return new SecretKeySpec(str.getBytes(ProtocolPackage.ServerEncoding), "AES");
    }

    public static boolean s(int i16) {
        return (i16 == 0 || 1 == i16 || 2 == i16 || 3 == i16) ? false : true;
    }
}
