package ed5;

import android.hardware.fingerprint.FingerprintManager;

/* loaded from: classes15.dex */
public class i extends FingerprintManager.AuthenticationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f220570a;

    public i(j jVar) {
        this.f220570a = jVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationError(int i16, CharSequence charSequence) {
        gd5.h.a("Soter.FingerprintManagerCompatApi23", "hy: lowest level return onAuthenticationError", new Object[0]);
        this.f220570a.a(i16, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationFailed() {
        gd5.h.a("Soter.FingerprintManagerCompatApi23", "hy: lowest level return onAuthenticationFailed", new Object[0]);
        a aVar = (a) this.f220570a;
        aVar.getClass();
        gd5.h.a("Soter.FingerprintManagerCompat", "soter: basic onAuthenticationFailed", new Object[0]);
        if (aVar.f220563a) {
            return;
        }
        gd5.h.e("Soter.FingerprintManagerCompat", "soter: using system anti brute force strategy", new Object[0]);
        aVar.f220564b.c();
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationHelp(int i16, CharSequence charSequence) {
        gd5.h.a("Soter.FingerprintManagerCompatApi23", "hy: lowest level return onAuthenticationHelp", new Object[0]);
        a aVar = (a) this.f220570a;
        aVar.getClass();
        gd5.h.a("Soter.FingerprintManagerCompat", "soter: basic onAuthenticationHelp", new Object[0]);
        if (aVar.f220563a) {
            return;
        }
        gd5.h.e("Soter.FingerprintManagerCompat", "soter: using system anti brute force strategy", new Object[0]);
        aVar.f220564b.d(i16, charSequence);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAuthenticationSucceeded(android.hardware.fingerprint.FingerprintManager.AuthenticationResult r7) {
        /*
            r6 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "Soter.FingerprintManagerCompatApi23"
            java.lang.String r3 = "hy: lowest level return onAuthenticationSucceeded"
            gd5.h.a(r2, r3, r1)
            android.hardware.fingerprint.FingerprintManager$CryptoObject r7 = r7.getCryptoObject()
            r1 = 0
            if (r7 != 0) goto L12
            goto L42
        L12:
            javax.crypto.Cipher r2 = r7.getCipher()
            if (r2 == 0) goto L22
            ed5.k r2 = new ed5.k
            javax.crypto.Cipher r7 = r7.getCipher()
            r2.<init>(r7)
            goto L43
        L22:
            java.security.Signature r2 = r7.getSignature()
            if (r2 == 0) goto L32
            ed5.k r2 = new ed5.k
            java.security.Signature r7 = r7.getSignature()
            r2.<init>(r7)
            goto L43
        L32:
            javax.crypto.Mac r2 = r7.getMac()
            if (r2 == 0) goto L42
            ed5.k r2 = new ed5.k
            javax.crypto.Mac r7 = r7.getMac()
            r2.<init>(r7)
            goto L43
        L42:
            r2 = r1
        L43:
            ed5.j r7 = r6.f220570a
            ed5.a r7 = (ed5.a) r7
            r7.getClass()
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r4 = "soter: basic onAuthenticationSucceeded"
            java.lang.String r5 = "Soter.FingerprintManagerCompat"
            gd5.h.a(r5, r4, r3)
            boolean r3 = r7.f220563a
            if (r3 == 0) goto L58
            goto L8c
        L58:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r3 = "soter: using system anti brute force strategy"
            gd5.h.e(r5, r3, r0)
            r0 = 1
            r7.f220563a = r0
            ed5.d r0 = new ed5.d
            if (r2 != 0) goto L67
            goto L84
        L67:
            javax.crypto.Cipher r3 = r2.f220572b
            if (r3 == 0) goto L71
            ed5.e r1 = new ed5.e
            r1.<init>(r3)
            goto L84
        L71:
            java.security.Signature r3 = r2.f220571a
            if (r3 == 0) goto L7b
            ed5.e r1 = new ed5.e
            r1.<init>(r3)
            goto L84
        L7b:
            javax.crypto.Mac r2 = r2.f220573c
            if (r2 == 0) goto L84
            ed5.e r1 = new ed5.e
            r1.<init>(r2)
        L84:
            r0.<init>(r1)
            ed5.c r7 = r7.f220564b
            r7.e(r0)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ed5.i.onAuthenticationSucceeded(android.hardware.fingerprint.FingerprintManager$AuthenticationResult):void");
    }
}
