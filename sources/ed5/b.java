package ed5;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;

/* loaded from: classes15.dex */
public class b implements f {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    @Override // ed5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r14, ed5.e r15, int r16, android.os.CancellationSignal r17, ed5.c r18, android.os.Handler r19) {
        /*
            r13 = this;
            r0 = r14
            r1 = r15
            r2 = 0
            if (r1 != 0) goto L6
            goto L25
        L6:
            javax.crypto.Cipher r3 = r1.f220567b
            if (r3 == 0) goto L10
            ed5.k r1 = new ed5.k
            r1.<init>(r3)
            goto L26
        L10:
            java.security.Signature r3 = r1.f220566a
            if (r3 == 0) goto L1a
            ed5.k r1 = new ed5.k
            r1.<init>(r3)
            goto L26
        L1a:
            javax.crypto.Mac r1 = r1.f220568c
            if (r1 == 0) goto L25
            ed5.k r3 = new ed5.k
            r3.<init>(r1)
            r1 = r3
            goto L26
        L25:
            r1 = r2
        L26:
            ed5.a r3 = new ed5.a
            r4 = r18
            r3.<init>(r4, r14)
            java.lang.String r4 = "android.permission.USE_FINGERPRINT"
            int r4 = ed5.l.a(r14, r4)
            r5 = 0
            java.lang.String r6 = "Soter.FingerprintManagerCompatApi23"
            if (r4 == 0) goto L40
            java.lang.String r0 = "soter: permission check failed: authenticate"
            java.lang.Object[] r1 = new java.lang.Object[r5]
            gd5.h.b(r6, r0, r1)
            goto L8a
        L40:
            java.lang.String r4 = "fingerprint"
            java.lang.Object r0 = r14.getSystemService(r4)     // Catch: java.lang.SecurityException -> L83
            r7 = r0
            android.hardware.fingerprint.FingerprintManager r7 = (android.hardware.fingerprint.FingerprintManager) r7     // Catch: java.lang.SecurityException -> L83
            if (r7 == 0) goto L7b
            if (r1 != 0) goto L4e
            goto L6b
        L4e:
            javax.crypto.Cipher r0 = r1.f220572b     // Catch: java.lang.SecurityException -> L83
            if (r0 == 0) goto L58
            android.hardware.fingerprint.FingerprintManager$CryptoObject r2 = new android.hardware.fingerprint.FingerprintManager$CryptoObject     // Catch: java.lang.SecurityException -> L83
            r2.<init>(r0)     // Catch: java.lang.SecurityException -> L83
            goto L6b
        L58:
            java.security.Signature r0 = r1.f220571a     // Catch: java.lang.SecurityException -> L83
            if (r0 == 0) goto L62
            android.hardware.fingerprint.FingerprintManager$CryptoObject r2 = new android.hardware.fingerprint.FingerprintManager$CryptoObject     // Catch: java.lang.SecurityException -> L83
            r2.<init>(r0)     // Catch: java.lang.SecurityException -> L83
            goto L6b
        L62:
            javax.crypto.Mac r0 = r1.f220573c     // Catch: java.lang.SecurityException -> L83
            if (r0 == 0) goto L6b
            android.hardware.fingerprint.FingerprintManager$CryptoObject r2 = new android.hardware.fingerprint.FingerprintManager$CryptoObject     // Catch: java.lang.SecurityException -> L83
            r2.<init>(r0)     // Catch: java.lang.SecurityException -> L83
        L6b:
            r8 = r2
            ed5.i r11 = new ed5.i     // Catch: java.lang.SecurityException -> L83
            r11.<init>(r3)     // Catch: java.lang.SecurityException -> L83
            r9 = r17
            r10 = r16
            r12 = r19
            r7.authenticate(r8, r9, r10, r11, r12)     // Catch: java.lang.SecurityException -> L83
            goto L8a
        L7b:
            java.lang.String r0 = "soter: fingerprint manager is null in authenticate! Should never happen"
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.SecurityException -> L83
            gd5.h.b(r6, r0, r1)     // Catch: java.lang.SecurityException -> L83
            goto L8a
        L83:
            java.lang.String r0 = "soter: triggered SecurityException in authenticate! Make sure you declared USE_FINGERPRINT in AndroidManifest.xml"
            java.lang.Object[] r1 = new java.lang.Object[r5]
            gd5.h.b(r6, r0, r1)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ed5.b.a(android.content.Context, ed5.e, int, android.os.CancellationSignal, ed5.c, android.os.Handler):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // ed5.f
    public boolean b(Context context) {
        int iHasEnrolledFingerprints = 0;
        iHasEnrolledFingerprints = 0;
        iHasEnrolledFingerprints = 0;
        if (l.a(context, "android.permission.USE_FINGERPRINT") != 0) {
            gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: permission check failed: hasEnrolledFingerprints", new Object[0]);
        } else {
            try {
                FingerprintManager fingerprintManager = (FingerprintManager) context.getSystemService(FingerprintManagerProxy.FINGERPRINT_SERVICE);
                if (fingerprintManager != null) {
                    iHasEnrolledFingerprints = fingerprintManager.hasEnrolledFingerprints();
                } else {
                    gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: fingerprint manager is null in hasEnrolledFingerprints! Should never happen", new Object[0]);
                }
            } catch (SecurityException unused) {
                gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: triggered SecurityException in hasEnrolledFingerprints! Make sure you declared USE_FINGERPRINT in AndroidManifest.xml", new Object[iHasEnrolledFingerprints]);
            }
        }
        return iHasEnrolledFingerprints;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // ed5.f
    public boolean isHardwareDetected(Context context) {
        int iIsHardwareDetected = 0;
        iIsHardwareDetected = 0;
        iIsHardwareDetected = 0;
        if (l.a(context, "android.permission.USE_FINGERPRINT") != 0) {
            gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: permission check failed: isHardwareDetected", new Object[0]);
        } else {
            try {
                FingerprintManager fingerprintManager = (FingerprintManager) context.getSystemService(FingerprintManagerProxy.FINGERPRINT_SERVICE);
                if (fingerprintManager != null) {
                    iIsHardwareDetected = fingerprintManager.isHardwareDetected();
                } else {
                    gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: fingerprint manager is null in isHardwareDetected! Should never happen", new Object[0]);
                }
            } catch (SecurityException unused) {
                gd5.h.b("Soter.FingerprintManagerCompatApi23", "soter: triggered SecurityException in isHardwareDetected! Make sure you declared USE_FINGERPRINT in AndroidManifest.xml", new Object[iIsHardwareDetected]);
            }
        }
        return iIsHardwareDetected;
    }
}
