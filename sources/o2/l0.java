package o2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class l0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f316004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f316005b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f316006c;

    public l0(t0 t0Var, p0 p0Var, int i16) {
        this.f316004a = t0Var;
        this.f316005b = p0Var;
        this.f316006c = i16;
    }

    @Override // o2.t0
    public Map c() {
        return this.f316004a.c();
    }

    @Override // o2.t0
    public void e() {
        p0 p0Var = this.f316005b;
        p0Var.f316031d = this.f316006c;
        this.f316004a.e();
        p0Var.a(p0Var.f316031d);
    }

    @Override // o2.t0
    public int getHeight() {
        return this.f316004a.getHeight();
    }

    @Override // o2.t0
    public int getWidth() {
        return this.f316004a.getWidth();
    }
}
