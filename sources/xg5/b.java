package xg5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f423588a = 0;

    static {
        new c();
    }

    public static int a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r9) throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "sePayConf"
            java.lang.String r1 = "configs"
            java.lang.String r2 = com.unionpay.utils.UPUtils.a(r9, r1)
            java.lang.String r3 = "mode"
            java.lang.String r3 = com.unionpay.utils.UPUtils.a(r9, r3)
            java.lang.String r4 = "or"
            java.lang.String r9 = com.unionpay.utils.UPUtils.a(r9, r4)
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            r5 = 0
            r6 = 2
            java.lang.String r7 = ""
            if (r4 != 0) goto L8f
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L8f
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            if (r4 != 0) goto L8f
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8f
            r4.<init>(r2)     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = "sign"
            java.lang.String r2 = xg5.e.b(r4, r2)     // Catch: java.lang.Exception -> L8f
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L3a:
            r3 = r5
        L3b:
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = r4.getString(r1)     // Catch: java.lang.Exception -> L8f
            byte[] r1 = android.util.Base64.decode(r1, r6)     // Catch: java.lang.Exception -> L8f
            r8.<init>(r1)     // Catch: java.lang.Exception -> L8f
            boolean r1 = r4.has(r0)     // Catch: java.lang.Exception -> L8f
            if (r1 == 0) goto L5c
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L8f
            byte[] r0 = android.util.Base64.decode(r0, r6)     // Catch: java.lang.Exception -> L8f
            r1.<init>(r0)     // Catch: java.lang.Exception -> L8f
            goto L5d
        L5c:
            r1 = r7
        L5d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L64
            r1 = r7
        L64:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
            r0.<init>()     // Catch: java.lang.Exception -> L8f
            r0.append(r8)     // Catch: java.lang.Exception -> L8f
            r0.append(r1)     // Catch: java.lang.Exception -> L8f
            r0.append(r9)     // Catch: java.lang.Exception -> L8f
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Exception -> L8f
            java.lang.String r9 = com.unionpay.utils.UPUtils.b(r9)     // Catch: java.lang.Exception -> L8f
            java.lang.String r9 = g(r9)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = com.unionpay.utils.UPUtils.forConfig(r3, r2)     // Catch: java.lang.Exception -> L8f
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L8f
            if (r1 != 0) goto L8f
            boolean r9 = r0.equals(r9)     // Catch: java.lang.Exception -> L8f
            if (r9 == 0) goto L8f
            goto L90
        L8f:
            r8 = r7
        L90:
            org.json.JSONArray r9 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lc4
            r9.<init>(r8)     // Catch: java.lang.Exception -> Lc4
            int r0 = r9.length()
        L99:
            if (r5 >= r0) goto Lc4
            java.lang.Object r1 = xg5.e.a(r9, r5)
            if (r1 == 0) goto Lc1
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r2 = "type"
            java.lang.String r2 = xg5.e.b(r1, r2)
            java.lang.String r3 = "app"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Lc1
            java.lang.String r9 = "ca"
            java.lang.String r9 = xg5.e.b(r1, r9)
            java.lang.String r0 = new java.lang.String
            byte[] r9 = android.util.Base64.decode(r9, r6)
            r0.<init>(r9)
            return r0
        Lc1:
            int r5 = r5 + 1
            goto L99
        Lc4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xg5.b.b(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044 A[Catch: NoSuchAlgorithmException | CertificateEncodingException -> 0x0051, Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {NoSuchAlgorithmException | CertificateEncodingException -> 0x0051, blocks: (B:27:0x003e, B:29:0x0044), top: B:39:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[Catch: Exception -> 0x005a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x005a, blocks: (B:4:0x0005, B:9:0x000f, B:13:0x0017, B:15:0x001b, B:17:0x001e, B:19:0x0023, B:20:0x002c, B:24:0x0036, B:27:0x003e, B:29:0x0044, B:32:0x0053), top: B:45:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(android.content.Context r3, java.lang.String r4, java.lang.String r5) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
        /*
            java.lang.String r0 = ""
            r1 = 0
            if (r3 == 0) goto La
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Exception -> L5a
            goto Lb
        La:
            r3 = r1
        Lb:
            if (r3 == 0) goto L14
            r2 = 64
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14 java.lang.Exception -> L5a
            goto L15
        L14:
            r3 = r1
        L15:
            if (r3 == 0) goto L5a
            android.content.pm.Signature[] r3 = r3.signatures     // Catch: java.lang.Exception -> L5a
            if (r3 == 0) goto L5a
            int r4 = r3.length     // Catch: java.lang.Exception -> L5a
            if (r4 <= 0) goto L5a
            r4 = 0
            r3 = r3[r4]     // Catch: java.lang.Exception -> L5a
            if (r3 == 0) goto L5a
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Exception -> L5a
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L5a
            r4.<init>(r3)     // Catch: java.lang.Exception -> L5a
            java.lang.String r3 = "X509"
            java.security.cert.CertificateFactory r3 = java.security.cert.CertificateFactory.getInstance(r3)     // Catch: java.security.cert.CertificateException -> L33 java.lang.Exception -> L5a
            goto L34
        L33:
            r3 = r1
        L34:
            if (r3 == 0) goto L3d
            java.security.cert.Certificate r3 = r3.generateCertificate(r4)     // Catch: java.security.cert.CertificateException -> L3d java.lang.Exception -> L5a
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: java.security.cert.CertificateException -> L3d java.lang.Exception -> L5a
            goto L3e
        L3d:
            r3 = r1
        L3e:
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L5a
            if (r3 == 0) goto L51
            byte[] r3 = r3.getEncoded()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L5a
            byte[] r3 = r4.digest(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L5a
            java.lang.String r3 = e(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L5a
            r1 = r3
        L51:
            if (r1 == 0) goto L5a
            java.lang.String r3 = ":"
            java.lang.String r3 = r1.replaceAll(r3, r0)     // Catch: java.lang.Exception -> L5a
            return r3
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xg5.b.c(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String d(InputStream inputStream, String str) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            try {
                int i16 = inputStream.read(bArr);
                if (i16 <= 0) {
                    return byteArrayOutputStream.toString(str);
                }
                byteArrayOutputStream.write(bArr, 0, i16);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static String e(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (int i16 = 0; i16 < bArr.length; i16++) {
            String hexString = Integer.toHexString(bArr[i16]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb6.append(hexString.toUpperCase());
            if (i16 < bArr.length - 1) {
                sb6.append(':');
            }
        }
        return sb6.toString();
    }

    public static boolean f(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = null;
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && !TextUtils.isEmpty(str)) {
                    packageInfo = packageManager.getPackageInfo(str, 0);
                }
            } catch (Exception unused) {
            }
        }
        return packageInfo != null;
    }

    public static String g(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb6 = new StringBuilder("");
        for (byte b16 : str.getBytes()) {
            sb6.append(charArray[(b16 & 240) >> 4]);
            sb6.append(charArray[b16 & 15]);
        }
        return sb6.toString().trim();
    }
}
