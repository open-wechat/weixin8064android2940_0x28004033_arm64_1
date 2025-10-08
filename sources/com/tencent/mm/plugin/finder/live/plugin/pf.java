package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class pf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f107844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f107845f;

    public pf(vf vfVar, Boolean bool, int i16) {
        this.f107843d = vfVar;
        this.f107844e = bool;
        this.f107845f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean bool = this.f107844e;
        int i16 = this.f107845f;
        vf vfVar = this.f107843d;
        vfVar.w1(bool, i16);
        vfVar.getClass();
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
        ((zd2.t4) vfVar.P0(zd2.t4.class)).f444096t = false;
    }
}
