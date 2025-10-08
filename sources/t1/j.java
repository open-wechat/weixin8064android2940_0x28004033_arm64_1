package t1;

import j1.b5;

/* loaded from: classes12.dex */
public final class j extends m {

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f360148f;

    /* renamed from: g, reason: collision with root package name */
    public int f360149g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16, s invalid, di5.l lVar) {
        super(i16, invalid, null);
        kotlin.jvm.internal.o.g(invalid, "invalid");
        this.f360148f = lVar;
        this.f360149g = 1;
    }

    @Override // t1.m
    public void c() {
        if (this.f360161c) {
            return;
        }
        k(this);
        this.f360161c = true;
        synchronized (z.f360214b) {
            int i16 = this.f360162d;
            if (i16 >= 0) {
                z.s(i16);
                this.f360162d = -1;
            }
        }
    }

    @Override // t1.m
    public di5.l f() {
        return this.f360148f;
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
        this.f360149g++;
    }

    @Override // t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        int i16 = this.f360149g - 1;
        this.f360149g = i16;
        if (i16 == 0) {
            a();
        }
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
        z.d(this);
        return new h(this.f360160b, this.f360159a, lVar, this);
    }
}
