package rb2;

import g32.i4;
import md2.k4;
import wq4.kd;
import wq4.oh5;
import wq4.or1;
import wq4.pr1;
import wq4.rq0;
import wq4.yh1;
import wq4.zh1;

/* loaded from: classes6.dex */
public final class k0 extends y {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f343987v = 0;

    /* renamed from: u, reason: collision with root package name */
    public final String f343988u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 params) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(params, "params");
        this.f343988u = "CgiFinderLiveCreateLottery";
        yh1 yh1Var = new yh1();
        yh1Var.set(2, Long.valueOf(params.f343991a));
        yh1Var.set(3, Long.valueOf(params.f343992b));
        String str = params.f343993c;
        yh1Var.set(4, Long.valueOf(ah0.v.Y(str)));
        yh1Var.set(5, Integer.valueOf(params.f343994d));
        yh1Var.set(6, params.f343995e);
        or1 or1Var = new or1();
        or1Var.set(0, Integer.valueOf(params.f343996f));
        or1Var.set(1, params.f343997g);
        or1Var.set(3, params.f344005o);
        yh1Var.set(7, or1Var);
        yh1Var.set(8, Integer.valueOf(params.f343999i));
        yh1Var.set(9, Integer.valueOf(params.f343998h));
        rq0 rq0VarA = i4.f235504a.a(6645);
        if (k4.f304092a.A1()) {
            rq0VarA.set(6, 3);
        }
        yh1Var.set(1, rq0VarA);
        yh1Var.set(10, str);
        yh1Var.set(11, Long.valueOf(params.f344000j));
        yh1Var.set(12, params.f344001k);
        yh1Var.set(13, params.f344002l);
        yh1Var.set(14, Integer.valueOf(params.f344003m));
        yh1Var.set(15, params.f344004n);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yh1Var;
        zh1 zh1Var = new zh1();
        zh1Var.set(0, new kd());
        kd kdVar = (kd) zh1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zh1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivecreatelottery";
        lVar.f66577d = 6645;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("FinderLiveLottery,init liveId:");
        sb6.append(yh1Var.getLong(2));
        sb6.append(",objectId:");
        sb6.append(yh1Var.getLong(3));
        sb6.append(",nonceId:");
        sb6.append(yh1Var.getString(10));
        sb6.append(",lotteryDuration:");
        sb6.append(yh1Var.getInteger(5));
        sb6.append(",lotteryDescription:");
        sb6.append(yh1Var.getString(6));
        sb6.append(",lotteryAttendType:");
        or1 or1Var2 = (or1) yh1Var.getCustom(7);
        sb6.append(or1Var2 != null ? Integer.valueOf(or1Var2.getInteger(0)) : null);
        sb6.append(",attendWording:");
        or1 or1Var3 = (or1) yh1Var.getCustom(7);
        sb6.append(or1Var3 != null ? or1Var3.getString(1) : null);
        sb6.append(",lotteryWinnerCnt:");
        sb6.append(yh1Var.getInteger(8));
        sb6.append(",opType:");
        sb6.append(yh1Var.getInteger(9));
        sb6.append(",setting_flag:");
        sb6.append(yh1Var.getLong(11));
        sb6.append(",claim_method:");
        pr1 pr1Var = (pr1) yh1Var.getCustom(13);
        sb6.append(pr1Var != null ? Integer.valueOf(pr1Var.getInteger(0)) : null);
        sb6.append('-');
        pr1 pr1Var2 = (pr1) yh1Var.getCustom(13);
        sb6.append(pr1Var2 != null ? pr1Var2.getString(1) : null);
        sb6.append(",lottery_method_id:");
        sb6.append(yh1Var.getInteger(14));
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderLiveCreateLottery", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zh1 resp = (zh1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343988u, "FinderLiveLottery [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ",result:" + ah0.b0.g(resp), null);
    }
}
