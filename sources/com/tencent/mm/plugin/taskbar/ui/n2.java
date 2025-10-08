package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public final class n2 implements l44.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f162748d;

    public n2(o2 o2Var) {
        this.f162748d = o2Var;
    }

    @Override // l44.g0
    public final void onDataChanged() {
        a2 a2Var = this.f162748d.f162751a;
        if (a2Var != null) {
            ((TaskBarView) a2Var).r1();
        }
    }
}
