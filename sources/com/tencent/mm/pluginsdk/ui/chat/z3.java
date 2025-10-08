package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a4 f180356d;

    public z3(a4 a4Var) {
        this.f180356d = a4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a4 a4Var = this.f180356d;
        if (a4Var.f179864d.p0()) {
            return;
        }
        a4Var.f179864d.f179719m.getSizeAnimController().a(true);
    }
}
