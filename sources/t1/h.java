package t1;

import j1.b5;

/* loaded from: classes12.dex */
public final class h extends m {

    /* renamed from: f */
    public final m f360144f;

    /* renamed from: g */
    public final di5.l f360145g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, s invalid, di5.l lVar, m parent) {
        super(i16, invalid, null);
        kotlin.jvm.internal.o.g(invalid, "invalid");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f360144f = parent;
        parent.j(this);
        if (lVar != null) {
            di5.l lVarF = parent.f();
            if (lVarF != null) {
                lVar = new g(lVar, lVarF);
            }
        } else {
            lVar = parent.f();
        }
        this.f360145g = lVar;
    }

    @Override // t1.m
    public void c() {
        if (this.f360161c) {
            return;
        }
        int i16 = this.f360160b;
        m mVar = this.f360144f;
        if (i16 != mVar.d()) {
            a();
        }
        mVar.k(this);
        this.f360161c = true;
        synchronized (z.f360214b) {
            int i17 = this.f360162d;
            if (i17 >= 0) {
                z.s(i17);
                this.f360162d = -1;
            }
        }
    }

    @Override // t1.m
    public di5.l f() {
        return this.f360145g;
    }

    @Override // t1.m
    public boolean g() {
        return true;
    }

    @Override // t1.m
    public di5.l h() {
        return null;
    }

    @Override // t1.m
    public void j(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.m
    public void l() {
    }

    @Override // t1.m
    public void m(z0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        b5 b5Var = z.f360213a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // t1.m
    public m r(di5.l lVar) {
        return new h(this.f360160b, this.f360159a, lVar, this.f360144f);
    }
}
