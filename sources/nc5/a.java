package nc5;

import android.content.Context;
import android.os.Build;
import pc5.d;
import qc5.e;
import vn.w0;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f310009a;

    /* renamed from: b, reason: collision with root package name */
    public final b f310010b;

    public a(Context context) {
        this.f310009a = null;
        this.f310009a = context;
        this.f310010b = new b(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0084 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static pc5.b a(android.content.Context r7, mc5.a r8, int r9) {
        /*
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            pc5.b r8 = new pc5.b
            r8.<init>()
            r8.f326571d = r9
            r8.f326572e = r0
            r8.f326573f = r0
            byte[] r9 = vc5.e.c(r0)
            r8.f326574g = r9
            java.lang.String r9 = "AppUtil"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            android.content.pm.PackageManager r7 = r7.getPackageManager()     // Catch: java.lang.Throwable -> L87
            r3 = 64
            android.content.pm.PackageInfo r7 = r7.getPackageInfo(r0, r3)     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L99
            android.content.pm.Signature[] r7 = r7.signatures     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L99
            int r3 = r7.length     // Catch: java.lang.Throwable -> L87
            if (r3 <= 0) goto L99
            r3 = r2
        L31:
            int r4 = r7.length     // Catch: java.lang.Throwable -> L87
            if (r3 >= r4) goto L99
            r4 = 5
            if (r3 >= r4) goto L99
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: java.lang.Throwable -> L87
            r5 = r7[r3]     // Catch: java.lang.Throwable -> L87
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L87
            byte[] r5 = r5.toByteArray()     // Catch: java.lang.Throwable -> L87
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L87
            java.security.cert.Certificate r4 = r4.generateCertificate(r6)     // Catch: java.lang.Throwable -> L52
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4     // Catch: java.lang.Throwable -> L52
            r6.close()     // Catch: java.io.IOException -> L56 java.lang.Throwable -> L87
            goto L56
        L52:
            r6.close()     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L87
        L55:
            r4 = r0
        L56:
            if (r4 == 0) goto L84
            byte[] r4 = r4.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L6f java.lang.Throwable -> L87
            java.lang.String r5 = "MD5"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.lang.Throwable -> L6a java.lang.Throwable -> L87
            r5.update(r4)     // Catch: java.lang.Throwable -> L6a java.lang.Throwable -> L87
            byte[] r4 = r5.digest()     // Catch: java.lang.Throwable -> L6a java.lang.Throwable -> L87
            goto L6b
        L6a:
            r4 = r0
        L6b:
            r1.add(r4)     // Catch: java.security.cert.CertificateEncodingException -> L6f java.lang.Throwable -> L87
            goto L84
        L6f:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r5.<init>()     // Catch: java.lang.Throwable -> L87
            java.lang.String r6 = "extractPkgCertMd5s(), CertificateEncodingException: "
            r5.append(r6)     // Catch: java.lang.Throwable -> L87
            r5.append(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L87
            vc5.g.a(r9, r4)     // Catch: java.lang.Throwable -> L87
        L84:
            int r3 = r3 + 1
            goto L31
        L87:
            r7 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "extractPkgCertMd5s(), Exception: "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            vc5.g.a(r9, r7)
        L99:
            int r7 = r1.size()
            r9 = 1
            if (r7 <= r9) goto Lbd
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8.f326589y = r7
            java.util.Iterator r7 = r1.iterator()
        Lab:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lbd
            java.lang.Object r9 = r7.next()
            byte[] r9 = (byte[]) r9
            java.util.ArrayList r1 = r8.f326589y
            r1.add(r9)
            goto Lab
        Lbd:
            r3 = 0
            r8.f326575h = r3
            r8.f326576i = r0
            r8.f326577m = r2
            r8.f326578n = r0
            r7 = 2
            r8.f326579o = r7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc5.a.a(android.content.Context, mc5.a, int):pc5.b");
    }

    public final d b() {
        d dVar = new d();
        try {
            dVar.f326604d = Build.FINGERPRINT;
            dVar.f326605e = vc5.d.b(false);
            dVar.f326606f = Build.BRAND;
            dVar.f326607g = w0.m();
            dVar.f326608h = Build.VERSION.SDK_INT;
            dVar.f326609i = Build.CPU_ABI;
            dVar.f326610m = vc5.d.a("ro.board.platform");
            dVar.f326611n = e.a();
        } catch (Exception unused) {
        }
        return dVar;
    }
}
