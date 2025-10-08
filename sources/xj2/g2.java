package xj2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.ui.MMActivity;
import nt0.kc;
import qb2.dd;
import qb2.e4;
import qb2.nc;
import wq4.cu1;
import wq4.j15;
import wq4.ms0;
import wq4.zk2;
import zd2.c6;
import zd2.d5;
import zd2.y6;

/* loaded from: classes3.dex */
public final class g2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f424134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f424135e;

    public g2(j2 j2Var, tb2.e eVar) {
        this.f424134d = j2Var;
        this.f424135e = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        dd ddVarK;
        String str;
        zk2 zk2Var;
        Boolean boolValueOf = Boolean.valueOf(this.f424134d.f424155i);
        j2 j2Var = this.f424134d;
        tb2.e eVar = this.f424135e;
        synchronized (boolValueOf) {
            com.tencent.mm.sdk.platformtools.m2.j(j2Var.f424152f, "count down looping", null);
            if (j2Var.f424155i) {
                com.tencent.mm.sdk.platformtools.m2.j(j2Var.f424152f, "cgi going,return ", null);
                return false;
            }
            nc ncVar = nc.f334681a;
            c6 c6Var = (c6) ncVar.i(c6.class);
            if ((c6Var == null || (zk2Var = c6Var.D) == null || zk2Var.getInteger(1) != 0) ? false : true) {
                return true;
            }
            y6 y6Var = ((d5) eVar.a(d5.class)).f443725g;
            j15 j15Var = y6Var != null ? y6Var.f444357e : null;
            if (y6Var == null || j15Var == null) {
                return false;
            }
            long jLongValue = ((Number) ((oh5.n) j2Var.f424153g).getValue()).longValue() - (kc.e() - j15Var.getInteger(2));
            if (!j2Var.f424154h.containsKey(Long.valueOf(y6Var.f444356d))) {
                j2Var.f424154h.put(Long.valueOf(y6Var.f444356d), new d2(false, false, false));
            }
            Object obj = j2Var.f424154h.get(Long.valueOf(y6Var.f444356d));
            kotlin.jvm.internal.o.d(obj);
            d2 d2Var = (d2) obj;
            if (jLongValue > 0) {
                return true;
            }
            if (!d2Var.f424118a) {
                ah0.v.V(new i2(R.string.e6w));
            }
            d2Var.f424118a = true;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.h0.dd((yc2.h0) mVarC, 7, 0, 0L, 0, 12, null);
            j2Var.f424155i = true;
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            if (x0Var != null && (ddVarK = ncVar.k(eVar)) != null) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                Context context = k0Var != null ? k0Var.getContext() : null;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context;
                long j16 = x0Var.f444317q.getLong(0);
                long j17 = x0Var.f444313m;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var == null || (str = v0Var.f444185n) == null) {
                    str = "";
                }
                String str2 = str;
                ms0 ms0Var = new ms0();
                ms0Var.set(0, 106);
                cu1 cu1Var = new cu1();
                cu1Var.set(0, Long.valueOf(y6Var.f444356d));
                ms0Var.set(1, j42.b.a(cu1Var));
                ((e4) ddVarK).W(mMActivity, j16, j17, str2, ms0Var, new f2(j2Var, y6Var, eVar));
            }
            return false;
        }
    }
}
