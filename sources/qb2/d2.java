package qb2;

import wq4.al1;

/* loaded from: classes.dex */
public final class d2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334253a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f334254b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f334255c;

    public d2(e4 e4Var, di5.p pVar, long j16) {
        this.f334253a = e4Var;
        this.f334254b = pVar;
        this.f334255c = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.f0 f0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        long j16 = this.f334255c;
        di5.p pVar = this.f334254b;
        e4 e4Var = this.f334253a;
        if (i16 != 0 || fVar.f66521b != 0 || fVar.f66523d == null) {
            f0Var = f0Var2;
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "[WeCoin] getWeCoinBalance rsp error, errType: " + fVar.f66520a + " errCode: " + fVar.f66521b, null);
            if (pVar != null) {
                pVar.invoke(-1L, Long.valueOf(j16));
                return f0Var;
            }
            return null;
        }
        zd2.q5 q5Var = (zd2.q5) e4Var.l(zd2.q5.class);
        float f16 = ((al1) fVar.f66523d).getLong(4);
        q5Var.f444023h = f16;
        long jC = nt0.kc.c() - q5Var.f444027o;
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", "checkUpdateHistoryConsumeBalanceCNY historyBalanceCNY: " + f16 + " curHistoryConsumeBalanceCNY: " + q5Var.f444023h + " offestTime: " + jC, null);
        if (jC > 30000) {
            q5Var.f444023h = f16;
        }
        zd2.q5 q5Var2 = (zd2.q5) e4Var.l(zd2.q5.class);
        float f17 = ((al1) fVar.f66523d).getLong(2);
        f0Var = f0Var2;
        long jC2 = nt0.kc.c() - q5Var2.f444027o;
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", "checkUpdateCurConsumeBalanceCNY newConsumeBalanceCNY: " + f17 + " curConsumeBalanceCNY: " + q5Var2.f444022g + " offestTime: " + jC2, null);
        if (jC2 > 30000) {
            q5Var2.f444022g = f17;
        }
        zd2.q5 q5Var3 = (zd2.q5) e4Var.l(zd2.q5.class);
        xd2.j jVar = new xd2.j(((al1) fVar.f66523d).getLong(1));
        com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "[WeCoin] getWeCoinBalance rsp success data = " + jVar + " curConsumeBalanceCNY: " + ((zd2.q5) e4Var.l(zd2.q5.class)).f444022g + " curHistoryConsumeBalanceCNY: " + ((zd2.q5) e4Var.l(zd2.q5.class)).f444023h, null);
        q5Var3.f444025m = jVar;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(((al1) fVar.f66523d).getLong(1)), Long.valueOf(j16));
            return f0Var;
        }
        return null;
    }
}
