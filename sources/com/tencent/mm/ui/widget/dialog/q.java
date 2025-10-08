package com.tencent.mm.ui.widget.dialog;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f198565d;

    public q(g0 g0Var) {
        this.f198565d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f198565d.dismiss();
    }
}
