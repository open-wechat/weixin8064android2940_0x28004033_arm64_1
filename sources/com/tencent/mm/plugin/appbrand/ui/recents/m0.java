package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class m0 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84897d;

    public m0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84897d = appBrandLauncherRecentsList;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        AppBrandLauncherRecentsList.U(this.f84897d, false, -1L, false);
    }
}
