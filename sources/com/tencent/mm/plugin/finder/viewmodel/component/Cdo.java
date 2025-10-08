package com.tencent.mm.plugin.finder.viewmodel.component;

/* renamed from: com.tencent.mm.plugin.finder.viewmodel.component.do */
/* loaded from: classes2.dex */
public final class Cdo implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ lo f126135d;

    public Cdo(lo loVar) {
        this.f126135d = loVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lo loVar = this.f126135d;
        loVar.D3().setAdapter(loVar.C3().a(loVar.getContext()));
    }
}
