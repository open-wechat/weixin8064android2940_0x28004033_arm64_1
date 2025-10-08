package jx2;

import com.tencent.mm.plugin.gwallet.GWalletUI;

/* loaded from: classes11.dex */
public class e implements kx2.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GWalletUI f284480a;

    public e(GWalletUI gWalletUI) {
        this.f284480a = gWalletUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // kx2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(kx2.j r4, android.content.Intent r5) {
        /*
            r3 = this;
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r5)
            java.lang.String r0 = "com.tencent.mm.gwallet.ACTION_PAY_RESPONSE"
            if (r5 != 0) goto L19
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r0)
            java.lang.String r0 = "RESPONSE_CODE"
            int r1 = r4.a()
            r5.putExtra(r0, r1)
            goto L1c
        L19:
            r5.setAction(r0)
        L1c:
            com.tencent.mm.plugin.gwallet.GWalletUI r0 = r3.f284480a
            r0.sendBroadcast(r5)
            int r4 = r4.f294489a
            r5 = 1
            r1 = 0
            if (r4 != 0) goto L29
            r2 = r5
            goto L2a
        L29:
            r2 = r1
        L2a:
            if (r2 != 0) goto L35
            r2 = 7
            if (r4 != r2) goto L31
            r4 = r5
            goto L32
        L31:
            r4 = r1
        L32:
            if (r4 != 0) goto L35
            goto L36
        L35:
            r5 = r1
        L36:
            if (r5 == 0) goto L41
            int r4 = com.tencent.mm.plugin.gwallet.GWalletUI.f133779f
            r4 = 0
            r0.setResult(r1, r4)
            r0.finish()
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jx2.e.a(kx2.j, android.content.Intent):void");
    }
}
