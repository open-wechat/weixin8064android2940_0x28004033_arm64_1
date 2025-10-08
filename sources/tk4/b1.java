package tk4;

/* loaded from: classes14.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final a1 f365230a = new a1(this);

    public final void a(long j16, String str) {
        if (str == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1379L, 14L, 1L, false);
        if (j16 > 0) {
            g0Var.idkeyStat(1379L, 15L, 1L, false);
            g0Var.idkeyStat(1379L, 16L, j16 / 1024, false);
        }
        a1 a1Var = this.f365230a;
        a1Var.b(str);
        a1Var.f365214b = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(ze.f r30, m71.e r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tk4.b1.b(ze.f, m71.e, java.lang.String):void");
    }
}
