package rb2;

import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.n12;
import wq4.oh5;
import wq4.q52;
import wq4.r52;
import wq4.rq0;
import wq4.s52;

/* loaded from: classes3.dex */
public final class y1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344081u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(long j16, long j17, int i16, String str, n12 recomendWord, al2 al2Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(recomendWord, "recomendWord");
        this.f344081u = "CgiFinderLiveSetProductRecommendWord";
        r52 r52Var = new r52();
        i4 i4Var = i4.f235504a;
        r52Var.set(1, i4Var.b(10767, al2Var));
        q52 q52Var = new q52();
        q52Var.set(0, Long.valueOf(j16));
        q52Var.set(1, Long.valueOf(j17));
        q52Var.set(2, Integer.valueOf(i16));
        q52Var.set(3, str == null ? "" : str);
        r52Var.set(2, q52Var);
        r52Var.set(3, j42.b.a(recomendWord));
        i4Var.h((rq0) r52Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(j16))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r52Var;
        s52 s52Var = new s52();
        s52Var.set(0, new kd());
        kd kdVar = (kd) s52Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = s52Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/finderlive_set_product_recommend_word";
        lVar.f66577d = 10767;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init object_id:");
        q52 q52Var2 = (q52) r52Var.getCustom(2);
        sb6.append(ah0.v.t(q52Var2 != null ? q52Var2.getLong(0) : 0L));
        sb6.append(",liveId:");
        q52 q52Var3 = (q52) r52Var.getCustom(2);
        sb6.append(q52Var3 != null ? Long.valueOf(q52Var3.getLong(1)) : null);
        sb6.append(",scene:");
        q52 q52Var4 = (q52) r52Var.getCustom(2);
        sb6.append(q52Var4 != null ? Integer.valueOf(q52Var4.getInteger(2)) : null);
        sb6.append(",username:");
        q52 q52Var5 = (q52) r52Var.getCustom(2);
        sb6.append(q52Var5 != null ? q52Var5.getString(3) : null);
        sb6.append(',');
        sb6.append(ah0.b0.g(recomendWord));
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderLiveSetProductRecommendWord", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        s52 resp = (s52) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344081u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
