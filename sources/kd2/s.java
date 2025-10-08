package kd2;

/* loaded from: classes.dex */
public final class s implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f288485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288486b;

    public s(g0 g0Var, kotlinx.coroutines.q qVar) {
        this.f288485a = g0Var;
        this.f288486b = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    @Override // pp4.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r6, java.lang.String[] r7, int[] r8) {
        /*
            r5 = this;
            kd2.g0 r7 = r5.f288485a
            java.lang.String r0 = r7.f288471d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onRequestPermissionsResult requestCode:"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            r0 = 16
            kotlinx.coroutines.q r1 = r5.f288486b
            if (r6 != r0) goto L94
            r0 = 0
            if (r8 == 0) goto L2a
            int r3 = r8.length
            r4 = 1
            if (r3 != 0) goto L25
            r3 = r4
            goto L26
        L25:
            r3 = r0
        L26:
            r3 = r3 ^ r4
            if (r3 != r4) goto L2a
            goto L2b
        L2a:
            r4 = r0
        L2b:
            if (r4 == 0) goto L3d
            r8 = r8[r0]
            if (r8 != 0) goto L3d
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.Object r6 = kotlin.Result.m311constructorimpl(r6)
            r1.resumeWith(r6)
            goto L9f
        L3d:
            java.lang.String r8 = r7.f288471d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "FinderLive request permission "
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r6 = " failed"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r6, r2)
            com.tencent.mm.ui.widget.dialog.r1 r6 = new com.tencent.mm.ui.widget.dialog.r1
            com.tencent.mm.ui.MMFragmentActivity r8 = r7.f288468a
            r6.<init>(r8)
            com.tencent.mm.ui.MMFragmentActivity r8 = r7.f288468a
            r0 = 2131765469(0x7f1028dd, float:1.91621E38)
            java.lang.String r8 = r8.getString(r0)
            r6.t(r8)
            com.tencent.mm.ui.MMFragmentActivity r8 = r7.f288468a
            r0 = 2131765468(0x7f1028dc, float:1.9162099E38)
            java.lang.String r8 = r8.getString(r0)
            r6.g(r8)
            com.tencent.mm.ui.MMFragmentActivity r8 = r7.f288468a
            r0 = 2131765467(0x7f1028db, float:1.9162097E38)
            java.lang.String r8 = r8.getString(r0)
            r6.n(r8)
            kd2.q r8 = new kd2.q
            r8.<init>(r7)
            r6.l(r8)
            kd2.r r7 = new kd2.r
            r7.<init>(r1)
            r6.e(r7)
            r6.o()
            goto L9f
        L94:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.Object r6 = kotlin.Result.m311constructorimpl(r6)
            r1.resumeWith(r6)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kd2.s.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
