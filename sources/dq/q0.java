package dq;

import androidx.recyclerview.widget.o1;

/* loaded from: classes10.dex */
public final class q0 implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f215389a;

    public q0(t0 t0Var) {
        this.f215389a = t0Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        o0 o0Var = this.f215389a.f215398c;
        if (o0Var != null) {
            o0Var.a(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        o0 o0Var = this.f215389a.f215398c;
        if (o0Var != null) {
            ((gq.x) o0Var).f255286a.notifyItemRangeInserted(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        o0 o0Var = this.f215389a.f215398c;
        if (o0Var != null) {
            ((gq.x) o0Var).f255286a.notifyItemRangeRemoved(i16, i17);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        o0 o0Var = this.f215389a.f215398c;
        if (o0Var != null) {
            ((gq.x) o0Var).f255286a.notifyItemMoved(i16, i17);
        }
    }
}
