package n11;

import android.text.TextUtils;
import wq4.s27;

/* loaded from: classes4.dex */
public abstract class a implements a65.a {
    public abstract Object b(String str, String str2, Object obj);

    public final String c(String str, String str2) {
        String str3 = "PredownloadCmdSequence$" + e() + '$' + str;
        if (TextUtils.isEmpty(str2)) {
            return str3;
        }
        return str3 + '$' + str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r15) {
        /*
            r14 = this;
            h65.c r15 = (h65.c) r15
            r0 = 1
            java.lang.Object r1 = r15.a(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            r3 = 2
            r4 = 0
            java.lang.String r5 = "MicroMsg.AppBrand.Predownload.AbstractCmd"
            if (r2 == 0) goto L23
            java.lang.String r1 = r14.e()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "precondition(%s) invalid appId"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r2, r1)
            goto Le0
        L23:
            java.lang.Object r2 = r15.a(r3)
            wq4.s27 r2 = r14.d(r2)
            if (r2 != 0) goto L3d
            java.lang.String r1 = r14.e()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "precondition(%s) null CmdBase"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r2, r1)
            goto Le0
        L3d:
            o11.f r6 = o11.f.INSTANCE
            int r7 = r2.f409550f
            o11.e r8 = o11.f.f315936e
            java.lang.Class r9 = r14.getClass()
            int r8 = r8.a(r9)
            r6.b(r7, r8)
            long r7 = com.tencent.mm.sdk.platformtools.x8.i1()
            int r9 = r2.f409548d
            long r9 = zc1.f0.b(r9)
            java.lang.String r11 = r14.e()
            java.lang.Long r12 = java.lang.Long.valueOf(r9)
            java.lang.Long r13 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12, r13}
            java.lang.String r12 = "precondition(%s) DealEndTime %d , now %d"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r12, r11)
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 >= 0) goto L82
            int r1 = r2.f409550f
            o11.e r2 = o11.f.f315937f
            java.lang.Class r5 = r14.getClass()
            int r2 = r2.a(r5)
            r6.b(r1, r2)
            goto Le0
        L82:
            java.lang.String r7 = r2.f409552h
            h21.u r8 = com.tencent.mm.plugin.appbrand.app.h9.ya()
            java.lang.String r7 = r14.c(r1, r7)
            java.lang.String r9 = "0"
            java.lang.String r7 = r8.G0(r7, r9)
            r8 = 0
            long r7 = com.tencent.mm.sdk.platformtools.x8.U(r7, r8)
            int r9 = r2.f409549e
            long r9 = zc1.f0.b(r9)
            java.lang.String r11 = r14.e()
            java.lang.Long r12 = java.lang.Long.valueOf(r7)
            java.lang.Long r13 = java.lang.Long.valueOf(r9)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12, r13}
            java.lang.String r12 = "precondition(%s), lastSeq %d, cmdSeq %d"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r12, r11)
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 <= 0) goto Lc8
            int r1 = r2.f409550f
            o11.e r2 = o11.f.f315938g
            java.lang.Class r5 = r14.getClass()
            int r2 = r2.a(r5)
            r6.b(r1, r2)
            goto Le0
        Lc8:
            if (r5 != 0) goto Le2
            boolean r1 = r14.f()
            if (r1 == 0) goto Ld1
            goto Lf3
        Ld1:
            int r1 = r2.f409550f
            o11.e r2 = o11.f.f315939h
            java.lang.Class r5 = r14.getClass()
            int r2 = r2.a(r5)
            r6.b(r1, r2)
        Le0:
            r1 = r4
            goto Lf4
        Le2:
            java.lang.String r2 = r2.f409552h
            java.lang.String r5 = java.lang.Long.toString(r9)
            h21.u r6 = com.tencent.mm.plugin.appbrand.app.h9.ya()
            java.lang.String r1 = r14.c(r1, r2)
            r6.x2(r1, r5)
        Lf3:
            r1 = r0
        Lf4:
            if (r1 != 0) goto Lff
            e65.b r15 = e65.u.b()
            r0 = 0
            r15.a(r0)
            goto L113
        Lff:
            java.lang.Object r1 = r15.a(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r15.a(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r15 = r15.a(r3)
            java.lang.Object r0 = r14.b(r1, r0, r15)
        L113:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n11.a.call(java.lang.Object):java.lang.Object");
    }

    public abstract s27 d(Object obj);

    public abstract String e();

    public boolean f() {
        return false;
    }
}
