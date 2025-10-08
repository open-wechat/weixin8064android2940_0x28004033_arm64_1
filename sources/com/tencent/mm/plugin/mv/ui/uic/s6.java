package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class s6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f142627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f142628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f142629f;

    public s6(t6 t6Var, long j16, long j17) {
        this.f142627d = t6Var;
        this.f142628e = j16;
        this.f142629f = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t6 t6Var = this.f142627d;
        l6 l6Var = (l6) ph5.n0.Y(t6Var.f142645e, t6Var.f142648h);
        if (l6Var != null) {
            if (l6Var.f142461e != null) {
                t6Var.B3().notifyItemChanged(t6Var.f142648h + t6Var.B3().X(), 2);
            }
            l6Var.f142464h = this.f142628e / this.f142629f;
            t6Var.B3().notifyItemChanged(t6Var.f142648h + t6Var.B3().X(), 2);
        }
    }
}
