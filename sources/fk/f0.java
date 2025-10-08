package fk;

import com.eclipsesource.mmv8.MultiContextNodeJS;

/* loaded from: classes8.dex */
public final class f0 extends u3 {

    /* renamed from: q, reason: collision with root package name */
    public static final ThreadLocal f229974q = new ThreadLocal();

    /* renamed from: o, reason: collision with root package name */
    public final g0 f229975o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f229976p;

    public f0(g0 g0Var, boolean z16) {
        super("MicroMsg.NodeJSRuntimeLooper", z16);
        this.f229975o = g0Var;
        this.f229976p = true;
    }

    @Override // fk.u3
    public void l() {
        super.l();
        this.f229976p = ((c0) this.f229975o).f229953a.A.handleMessage(true);
    }

    @Override // fk.u3
    public void o() {
        super.o();
        this.f229976p = ((c0) this.f229975o).f229953a.A.handleMessage(false);
        n(new di5.a() { // from class: fk.f0$$a
            @Override // di5.a
            public final Object invoke() {
                return "loopTask end: UvLoopAlive=" + this.f229977d.f229976p;
            }
        });
    }

    @Override // fk.u3
    public void p() {
        MultiContextNodeJS multiContextNodeJS;
        super.p();
        g0 g0Var = this.f229975o;
        if (g0Var == null || (multiContextNodeJS = ((c0) g0Var).f229953a.A) == null) {
            return;
        }
        multiContextNodeJS.closeUVLoop();
    }

    @Override // fk.u3
    public void q() {
        g0 g0Var = this.f229975o;
        if (g0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "onQuit wakeUpUVLoop", null);
            MultiContextNodeJS multiContextNodeJS = ((c0) g0Var).f229953a.A;
            if (multiContextNodeJS != null) {
                multiContextNodeJS.wakeUpUVLoop();
            }
        }
    }

    @Override // fk.u3
    public void r() {
        MultiContextNodeJS multiContextNodeJS;
        g0 g0Var = this.f229975o;
        if (g0Var == null || (multiContextNodeJS = ((c0) g0Var).f229953a.A) == null) {
            return;
        }
        multiContextNodeJS.wakeUpUVLoop();
    }

    @Override // fk.u3
    public void s() {
        MultiContextNodeJS multiContextNodeJS;
        g0 g0Var = this.f229975o;
        if (g0Var == null || m() || (multiContextNodeJS = ((c0) g0Var).f229953a.A) == null) {
            return;
        }
        multiContextNodeJS.wakeUpUVLoop();
    }

    @Override // fk.u3
    public boolean u() {
        return !this.f229976p && super.u();
    }
}
