package um;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.service.w1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import pp2.k5;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class z0 extends h {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f374249n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f374250o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374249n = oh5.h.a(new y0(this));
        this.f374250o = oh5.h.a(new x0(this));
    }

    @Override // um.h
    public void B3(boolean z16) {
        if (this.f374181d != null) {
            if (!d3.O3(Q3())) {
                super.B3(z16);
                return;
            }
            k5 k5Var = (k5) bv4.n0.c(k5.class);
            kotlin.jvm.internal.o.d(this.f374181d);
            ((w1) ((k5) bv4.n0.c(k5.class))).da(Q3());
            k5Var.getClass();
        }
    }

    @Override // um.h
    public void D3(Boolean bool, boolean z16) {
        if (((Boolean) ((oh5.n) this.f374250o).getValue()).booleanValue()) {
            super.D3(bool, z16);
        }
    }

    @Override // um.h
    public boolean F3() {
        d3 d3Var = this.f374181d;
        if (d3Var != null) {
            return d3Var.y2();
        }
        return false;
    }

    @Override // um.h
    public boolean G3() {
        if (d3.O3(Q3())) {
            return ((w1) ((k5) bv4.n0.c(k5.class))).da(Q3());
        }
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        d3 d3Var = this.f374181d;
        return q3VarGa.M(d3Var != null ? d3Var.h1() : null);
    }

    @Override // um.h
    public String I3() {
        return Q3();
    }

    @Override // um.h
    public String L3() {
        return "MicroMsg.SingleRoomOperationUIC";
    }

    @Override // um.h
    public void M3(boolean z16) {
        if (((Boolean) ((oh5.n) this.f374250o).getValue()).booleanValue()) {
            super.M3(z16);
        } else {
            super.M3(true);
        }
    }

    public final String Q3() {
        return (String) ((oh5.n) this.f374249n).getValue();
    }
}
