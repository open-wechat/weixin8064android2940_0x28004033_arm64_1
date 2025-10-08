package sg;

import nh.w0;
import yg.c1;

/* loaded from: classes11.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final t f355762d;

    /* renamed from: e, reason: collision with root package name */
    public final int f355763e;

    /* renamed from: f, reason: collision with root package name */
    public final float f355764f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f355765g;

    public q(t inspector, int i16, float f16) {
        kotlin.jvm.internal.o.g(inspector, "inspector");
        this.f355762d = inspector;
        this.f355763e = i16;
        this.f355764f = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var;
        if (this.f355765g || (c1Var = this.f355762d.f355774c) == null || !(c1Var instanceof w0)) {
            return;
        }
        w0 w0Var = (w0) c1Var;
        if (w0Var.E()) {
            w0 w0VarM = w0Var.m();
            w0VarM.l();
            w0VarM.q(new p(w0VarM, this));
        }
    }
}
