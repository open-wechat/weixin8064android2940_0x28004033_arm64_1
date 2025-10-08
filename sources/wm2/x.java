package wm2;

import com.tencent.mm.ui.tools.z3;

/* loaded from: classes2.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f393655d;

    public x(c0 c0Var) {
        this.f393655d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f393655d;
        ((z3) ((oh5.n) c0Var.f393576f).getValue()).e();
        c0Var.f393574d.showVKB();
    }
}
