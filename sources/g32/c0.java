package g32;

import com.tencent.mm.plugin.finder.storage.a20;
import nt0.kc;
import wq4.al2;
import wq4.hs6;
import wq4.kd;
import wq4.kx0;
import wq4.lx0;
import wq4.nh5;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class c0 extends qp2.j {

    /* renamed from: x, reason: collision with root package name */
    public static long f235383x;

    /* renamed from: t, reason: collision with root package name */
    public final o4 f235384t;

    /* renamed from: u, reason: collision with root package name */
    public final String f235385u;

    /* renamed from: v, reason: collision with root package name */
    public final kx0 f235386v;

    /* renamed from: w, reason: collision with root package name */
    public final long f235387w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(o4 params, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(params, "params");
        this.f235384t = params;
        this.f235385u = "Finder.CgiFinderFavFeed";
        long jC = kc.c();
        this.f235387w = jC;
        long j16 = f235383x;
        if (jC < j16) {
            f235383x = 1 + j16;
            this.f235387w = j16;
        }
        f235383x = this.f235387w;
        kx0 kx0Var = new kx0();
        this.f235386v = kx0Var;
        a20 a20Var = a20.f118939a;
        long j17 = params.f235609a;
        kx0Var.set(2, Long.valueOf(j17));
        kx0Var.set(4, params.f235610b);
        kx0Var.set(5, Long.valueOf(this.f235387w));
        kx0Var.set(6, np2.c.f(al2Var));
        boolean z16 = params.f235611c;
        kx0Var.set(3, Integer.valueOf(z16 ? 1 : 2));
        i4 i4Var = i4.f235504a;
        kx0Var.set(1, i4Var.b(3515, al2Var));
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kx0Var.set(7, fk2.f3.Qd((fk2.f3) mVarC, params.f235609a, al2Var != null ? al2Var.getInteger(5) : 0, al2Var != null ? al2Var.getInteger(7) : 0, null, 8, null));
        kx0Var.set(8, Integer.valueOf(params.f235613e));
        kx0Var.set(9, params.f235615g);
        i4Var.h((rq0) kx0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j17))), al2Var);
        if (kx0Var.getInteger(3) == 1) {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            xc3.r rVar = xc3.r.INSTANCE;
            nh5Var.d(rVar.Ug("ce_feed_fav"));
            hs6Var.f401006e = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(rVar.l());
            hs6Var.f401007f = nh5Var2;
            rq0 rq0Var = (rq0) kx0Var.getCustom(1);
            if (rq0Var != null) {
                rq0Var.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
            }
            yo3.l.INSTANCE.b(540999701);
        }
        StringBuilder sb6 = new StringBuilder("likeId:");
        long j18 = this.f235387w;
        sb6.append(j18);
        sb6.append(" objectId:");
        sb6.append(kx0Var.getLong(2));
        sb6.append(" opType:");
        sb6.append(kx0Var.getInteger(3));
        sb6.append(" likeId:");
        sb6.append(kx0Var.getLong(5));
        sb6.append(" username:");
        sb6.append(kx0Var.getString(6));
        sb6.append(" action:");
        sb6.append(z16);
        sb6.append(" sourceType:");
        sb6.append(params.f235613e);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderFavFeed", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = kx0Var;
        lx0 lx0Var = new lx0();
        lx0Var.set(0, new kd());
        kd kdVar = (kd) lx0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = lx0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfav";
        lVar.f66577d = 3515;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderFavFeed", "likeId:" + j18 + " CgiFinderLikeComment init " + kx0Var.getLong(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        lx0 resp = (lx0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("likeId:");
        sb6.append(this.f235387w);
        sb6.append(" [onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" objectId:");
        kx0 kx0Var = this.f235386v;
        sb6.append(kx0Var.getLong(2));
        sb6.append(" opType:");
        sb6.append(kx0Var.getInteger(3));
        sb6.append(" likeId:");
        sb6.append(kx0Var.getLong(5));
        sb6.append(" username:");
        sb6.append(kx0Var.getString(6));
        sb6.append(" action:");
        sb6.append(this.f235384t.f235611c);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235385u, sb6.toString(), null);
        xp2.d.f425846a.h(i16, i17, str);
    }
}
