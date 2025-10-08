package ae2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import md2.j4;
import wq4.dp1;
import wq4.rp1;
import x52.nl;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class j extends zd2.e {

    /* renamed from: f */
    public final h2 f2643f;

    /* renamed from: g */
    public boolean f2644g;

    /* renamed from: h */
    public dp1 f2645h;

    /* renamed from: i */
    public rp1 f2646i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f2643f = q2.b(0, 1, null, 5, null);
    }

    public final int A3() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.U).getValue()).p()).intValue();
    }

    public final int B3() {
        rp1 rp1Var = this.f2646i;
        if (rp1Var == null) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(rp1Var.getInteger(1));
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    public final int C3() {
        rp1 rp1Var = this.f2646i;
        if (rp1Var == null) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(rp1Var.getInteger(0));
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    public final int D3() {
        rp1 rp1Var = this.f2646i;
        if (rp1Var != null) {
            return rp1Var.getInteger(2);
        }
        return 1;
    }

    public final boolean E3() {
        return A3() > 0 && ((x0) business(x0.class)).N3();
    }

    public final boolean F3() {
        Boolean bool = ((v0) business(v0.class)).f444133d2;
        if (!(bool != null ? bool.booleanValue() : false)) {
            return false;
        }
        rp1 rp1Var = this.f2646i;
        return (rp1Var != null ? rp1Var.getInteger(4) : 0) == 1;
    }

    public final void G3(dp1 dp1Var) {
        this.f2645h = dp1Var;
        StringBuilder sb6 = new StringBuilder("set guide data: ");
        sb6.append(dp1Var != null ? dp1Var.getString(2) : null);
        sb6.append(" limitation: ");
        sb6.append(dp1Var != null ? Integer.valueOf(dp1Var.getInteger(4)) : null);
        m2.j("LiveKTVSlice", sb6.toString(), null);
    }

    public final void I3(rp1 rp1Var) {
        this.f2646i = rp1Var;
        j4 j4Var = j4.f304079a;
        if (j4Var.E()) {
            nl nlVar = nl.f420402a;
            oh5.g gVar = nl.Q;
            if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() > 0) {
                if (this.f2646i == null) {
                    this.f2646i = new rp1();
                }
                rp1 rp1Var2 = this.f2646i;
                if (rp1Var2 != null) {
                    rp1Var2.set(0, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue()));
                }
            }
        }
        if (j4Var.E()) {
            nl nlVar2 = nl.f420402a;
            oh5.g gVar2 = nl.T;
            if (((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue() > 0) {
                if (this.f2646i == null) {
                    this.f2646i = new rp1();
                }
                rp1 rp1Var3 = this.f2646i;
                if (rp1Var3 != null) {
                    rp1Var3.set(1, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar2).getValue()).p()).intValue()));
                }
            }
        }
        if (j4Var.E()) {
            nl nlVar3 = nl.f420402a;
            oh5.g gVar3 = nl.R;
            if (((Number) ((o32.g) ((oh5.n) gVar3).getValue()).p()).intValue() > 0) {
                if (this.f2646i == null) {
                    this.f2646i = new rp1();
                }
                rp1 rp1Var4 = this.f2646i;
                if (rp1Var4 != null) {
                    rp1Var4.set(2, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar3).getValue()).p()).intValue()));
                }
            }
        }
        if (j4Var.E()) {
            nl nlVar4 = nl.f420402a;
            oh5.g gVar4 = nl.S;
            if (((Number) ((o32.g) ((oh5.n) gVar4).getValue()).p()).intValue() > 0) {
                if (this.f2646i == null) {
                    this.f2646i = new rp1();
                }
                rp1 rp1Var5 = this.f2646i;
                if (rp1Var5 != null) {
                    rp1Var5.set(3, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar4).getValue()).p()).intValue()));
                }
            }
        }
        if (j4Var.E()) {
            if (this.f2646i == null) {
                this.f2646i = new rp1();
            }
            rp1 rp1Var6 = this.f2646i;
            if (rp1Var6 != null) {
                rp1Var6.set(4, Integer.valueOf(((Number) ((o32.g) ((oh5.n) nl.M).getValue()).p()).intValue() > 0 ? 1 : 0));
            }
        }
        StringBuilder sb6 = new StringBuilder("updateFinderLiveKtvExtInfo scoreFlag: ");
        rp1 rp1Var7 = this.f2646i;
        sb6.append(rp1Var7 != null ? Integer.valueOf(rp1Var7.getInteger(0)) : null);
        sb6.append(" reverbFlag: ");
        rp1 rp1Var8 = this.f2646i;
        sb6.append(rp1Var8 != null ? Integer.valueOf(rp1Var8.getInteger(1)) : null);
        sb6.append(" ktv_volume_strategy_flag: ");
        rp1 rp1Var9 = this.f2646i;
        sb6.append(rp1Var9 != null ? Integer.valueOf(rp1Var9.getInteger(2)) : null);
        sb6.append(" bluetoothFlag: ");
        rp1 rp1Var10 = this.f2646i;
        sb6.append(rp1Var10 != null ? Integer.valueOf(rp1Var10.getInteger(3)) : null);
        sb6.append(" singingStrategyFlag: ");
        rp1 rp1Var11 = this.f2646i;
        sb6.append(rp1Var11 != null ? Integer.valueOf(rp1Var11.getInteger(4)) : null);
        m2.j("LiveKTVSlice", sb6.toString(), null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        G3(null);
    }
}
