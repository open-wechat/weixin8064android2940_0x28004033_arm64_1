package com.tencent.mm.plugin.scanner.ui;

/* loaded from: classes3.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f150452d;

    public y3(z3 z3Var) {
        this.f150452d = z3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranslationResultUI translationResultUI = this.f150452d.f150459d;
        f4 f4Var = translationResultUI.f150146p;
        f4Var.f150208d = translationResultUI.f150145o;
        f4Var.notifyDataSetChanged();
    }
}
