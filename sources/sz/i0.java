package sz;

/* loaded from: classes8.dex */
public class i0 extends com.tencent.mm.sdk.event.n {
    public i0() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r16) {
        /*
            r15 = this;
            r0 = r16
            com.tencent.mm.autogen.events.WeChatFrontBackEvent r0 = (com.tencent.mm.autogen.events.WeChatFrontBackEvent) r0
            oy1.e r1 = oy1.e.Hb()
            r1.getClass()
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = 7
            java.lang.String r5 = "MicroMsg.ExptService"
            if (r0 == 0) goto Lce
            dl.e20 r6 = r0.f52319g
            int r6 = r6.f212678a
            if (r6 != r4) goto Lce
            r6 = 1
            r1.aa(r6)
            boolean r7 = rg0.j1.a()
            java.lang.String r8 = "it is not mm process, why you call update expt?"
            r9 = 3600(0xe10, float:5.045E-42)
            java.lang.String r10 = "account is not ready, don't get expt config"
            r11 = 0
            if (r7 != 0) goto L30
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r11)
            goto L39
        L30:
            boolean r7 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r7 != 0) goto L3b
            com.tencent.mm.sdk.platformtools.m2.s(r5, r8, r11)
        L39:
            r7 = r3
            goto L80
        L3b:
            rg0.b0 r7 = rg0.j1.u()
            com.tencent.mm.storage.r2 r7 = r7.d()
            com.tencent.mm.storage.y2 r12 = com.tencent.mm.storage.y2.USERINFO_GET_EXPT_APP_LAST_TIME_SEC_INT
            java.lang.Object r7 = r7.m(r12, r3)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            rg0.b0 r12 = rg0.j1.u()
            com.tencent.mm.storage.r2 r12 = r12.d()
            com.tencent.mm.storage.y2 r13 = com.tencent.mm.storage.y2.USERINFO_GET_EXPT_APP_INTERVAL_SEC_INT
            r14 = 86400(0x15180, float:1.21072E-40)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r12 = r12.m(r13, r14)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            if (r12 > r9) goto L72
            java.lang.String r12 = "interval is less than 1 hour, something warn here!!!"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r12, r11)
            r12 = r9
        L72:
            long r13 = (long) r7
            long r13 = com.tencent.mm.sdk.platformtools.x8.H1(r13)
            r7 = r3
            long r2 = (long) r12
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 < 0) goto L80
            r1.Mc(r6)
        L80:
            boolean r2 = rg0.j1.a()
            if (r2 != 0) goto L8a
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r11)
            goto Lce
        L8a:
            boolean r2 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r2 != 0) goto L94
            com.tencent.mm.sdk.platformtools.m2.s(r5, r8, r11)
            goto Lce
        L94:
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_REPORT_EXPT_APP_LAST_TIME_SEC_INT
            java.lang.Object r2 = r2.m(r3, r7)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            iw1.d0 r3 = iw1.d0.clicfg_new_expt_report
            int r3 = r1.sa(r3, r9)
            if (r3 > 0) goto Lb1
            goto Lce
        Lb1:
            long r6 = (long) r2
            long r6 = com.tencent.mm.sdk.platformtools.x8.H1(r6)
            long r2 = (long) r3
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 < 0) goto Lce
            hw1.a r2 = hw1.a.a()
            r2.getClass()
            com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
            hw1.c r3 = new hw1.c
            r3.<init>()
            r2.g(r3)
        Lce:
            if (r0 == 0) goto Lea
            dl.e20 r0 = r0.f52319g
            int r0 = r0.f212678a
            if (r0 != r4) goto Lea
            java.lang.String r0 = "clicfg_test_tapd_ios"
            java.lang.String r2 = "-1"
            r3 = 0
            java.lang.String r0 = r1.Ka(r0, r2, r3)
            java.lang.String r1 = "test y and expt result. clicfg_test_tapd_ios = [%s]"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)
            goto Leb
        Lea:
            r3 = 0
        Leb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: sz.i0.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
