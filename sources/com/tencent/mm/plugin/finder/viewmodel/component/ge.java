package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class ge implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ie f126454d;

    public ge(ie ieVar) {
        this.f126454d = ieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ie ieVar = this.f126454d;
        tw4.d5 d5Var = ieVar.f126663q;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        ieVar.f126663q = null;
    }
}
