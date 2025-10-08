package i44;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;

/* loaded from: classes9.dex */
public final class k0 implements j0 {

    /* renamed from: a */
    public final j0 f266814a;

    /* renamed from: b */
    public final /* synthetic */ n0 f266815b;

    public k0(n0 n0Var, j0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f266815b = n0Var;
        this.f266814a = delegate;
    }

    @Override // i44.j0
    public boolean a(float f16, float f17) {
        return this.f266814a.a(f16, f17);
    }

    @Override // i44.j0
    public void b(LocalUsageInfo localUsageInfo, int i16, int i17) {
        this.f266814a.b(localUsageInfo, i16, i17);
    }

    @Override // i44.j0
    public void c(td1.n0 n0Var, int i16) {
        this.f266814a.c(n0Var, i16);
        this.f266815b.m();
    }

    @Override // i44.j0
    public void d(int i16, td1.n0 n0Var) {
        this.f266814a.d(i16, n0Var);
    }

    @Override // i44.j0
    public void e() {
        this.f266814a.e();
    }

    @Override // i44.j0
    public void f() {
        this.f266814a.f();
    }

    @Override // i44.j0
    public void g(float f16) {
        this.f266815b.l(f16);
    }

    @Override // i44.j0
    public void h(td1.n0 n0Var, boolean z16) {
        this.f266814a.h(n0Var, z16);
    }

    @Override // i44.j0
    public int i() {
        return this.f266814a.i();
    }

    @Override // i44.j0
    public boolean j() {
        return this.f266814a.j();
    }

    @Override // i44.j0
    public View k() {
        return this.f266814a.k();
    }

    @Override // i44.j0
    public void l(int i16, td1.n0 n0Var) {
        this.f266814a.l(i16, n0Var);
    }

    @Override // i44.j0
    public boolean m() {
        return this.f266814a.m();
    }

    @Override // i44.j0
    public void n(boolean z16) {
        this.f266814a.n(z16);
    }

    @Override // i44.j0
    public void o(h3 h3Var, View view, td1.n0 n0Var, int i16) {
        this.f266814a.o(h3Var, view, n0Var, i16);
    }

    @Override // i44.j0
    public void p(td1.n0 n0Var, int i16) {
        this.f266814a.p(n0Var, i16);
        this.f266815b.m();
    }

    @Override // i44.j0
    public void q(int i16) {
        this.f266814a.q(i16);
    }

    @Override // i44.j0
    public void r(td1.n0 n0Var, int i16) {
        this.f266814a.r(n0Var, i16);
    }
}
