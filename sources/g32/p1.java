package g32;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import nt0.kc;
import wq4.al2;
import wq4.d81;
import wq4.e81;
import wq4.f81;
import wq4.hs6;
import wq4.kd;
import wq4.nh5;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class p1 extends qp2.j {

    /* renamed from: x, reason: collision with root package name */
    public static long f235625x;

    /* renamed from: t, reason: collision with root package name */
    public final p4 f235626t;

    /* renamed from: u, reason: collision with root package name */
    public final String f235627u;

    /* renamed from: v, reason: collision with root package name */
    public final e81 f235628v;

    /* renamed from: w, reason: collision with root package name */
    public final long f235629w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(p4 params, al2 al2Var) {
        d81 d81Var;
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(params, "params");
        this.f235626t = params;
        this.f235627u = "Finder.CgiFinderLikeFeed";
        long jC = kc.c();
        this.f235629w = jC;
        long j16 = f235625x;
        if (jC < j16) {
            f235625x = 1 + j16;
            this.f235629w = j16;
        }
        f235625x = this.f235629w;
        e81 e81Var = new e81();
        this.f235628v = e81Var;
        a20 a20Var = a20.f118939a;
        long j17 = params.f235631a;
        e81Var.set(1, Long.valueOf(j17));
        e81Var.set(8, params.f235632b);
        e81Var.set(4, Long.valueOf(this.f235629w));
        e81Var.set(6, np2.c.f(al2Var));
        e81Var.set(7, Integer.valueOf(params.f235635e));
        e81Var.set(15, Integer.valueOf(params.f235636f));
        String str = params.f235638h;
        if (str != null) {
            d81Var = new d81();
            d81Var.set(0, str);
            d81Var.set(1, str);
        } else {
            d81Var = null;
        }
        e81Var.set(18, d81Var);
        boolean z16 = params.f235633c;
        e81Var.set(3, Integer.valueOf(z16 ? 3 : 4));
        e81Var.set(12, Integer.valueOf(params.f235634d ? 1 : 0));
        i4 i4Var = i4.f235504a;
        e81Var.set(9, i4Var.b(3710, al2Var));
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        long j18 = params.f235631a;
        rq0 rq0Var = (rq0) e81Var.getCustom(9);
        e81Var.set(10, fk2.f3.Qd(f3Var, j18, rq0Var != null ? rq0Var.getInteger(1) : 0, al2Var != null ? al2Var.getInteger(7) : 0, null, 8, null));
        Object obj = params.f235637g;
        if (obj != null) {
            e81Var.set(16, obj);
        }
        rq0 rq0Var2 = (rq0) e81Var.getCustom(9);
        rq0 rq0Var3 = (rq0) e81Var.getCustom(9);
        i4Var.h(rq0Var2, ph5.b0.c(new oh5.l(Integer.valueOf(rq0Var3 != null ? rq0Var3.getInteger(1) : 0), Long.valueOf(j17))), al2Var);
        if (e81Var.getInteger(3) == 3) {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            xc3.r rVar = xc3.r.INSTANCE;
            nh5Var.d(rVar.Ug("ce_feed_like"));
            hs6Var.f401006e = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(rVar.l());
            hs6Var.f401007f = nh5Var2;
            rq0 rq0Var4 = (rq0) e81Var.getCustom(9);
            if (rq0Var4 != null) {
                rq0Var4.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
            }
            yo3.l.INSTANCE.Zf(540999691, 5);
        }
        StringBuilder sb6 = new StringBuilder("likeId:");
        long j19 = this.f235629w;
        sb6.append(j19);
        sb6.append(" objectId:");
        sb6.append(e81Var.getLong(1));
        sb6.append(" opType:");
        sb6.append(e81Var.getInteger(3));
        sb6.append(" likeId:");
        sb6.append(e81Var.getLong(4));
        sb6.append(" username:");
        sb6.append(e81Var.getString(6));
        sb6.append(" action:");
        sb6.append(z16);
        sb6.append(", private:");
        sb6.append(params.f235634d);
        sb6.append(" sourceType:");
        sb6.append(params.f235636f);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLikeFeed", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = e81Var;
        f81 f81Var = new f81();
        f81Var.set(0, new kd());
        kd kdVar = (kd) f81Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = f81Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlike";
        lVar.f66577d = 3710;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLikeFeed", "likeId:" + j19 + " CgiFinderLikeComment init " + e81Var.getLong(1), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        f81 resp = (f81) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("likeId:");
        sb6.append(this.f235629w);
        sb6.append(" [onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" objectId:");
        e81 e81Var = this.f235628v;
        sb6.append(e81Var.getLong(1));
        sb6.append(" opType:");
        sb6.append(e81Var.getInteger(3));
        sb6.append(" likeId:");
        sb6.append(e81Var.getLong(4));
        sb6.append(" username:");
        sb6.append(e81Var.getString(6));
        sb6.append(" action:");
        sb6.append(this.f235626t.f235633c);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235627u, sb6.toString(), null);
        xp2.d dVar = xp2.d.f425846a;
        dVar.h(i16, i17, str);
        dVar.d(i16, i17, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d1i));
        dVar.f(i16, i17, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d1h));
    }
}
