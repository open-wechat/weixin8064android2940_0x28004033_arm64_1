package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class i0 implements androidx.recyclerview.widget.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84862a;

    public i0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84862a = appBrandLauncherRecentsList;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        this.f84862a.f84787y.notifyItemRangeChanged(i16, i17, obj);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f84862a.f84787y.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84862a;
        appBrandLauncherRecentsList.T.f84920a.I.f84799t = true;
        appBrandLauncherRecentsList.f84787y.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84862a;
        appBrandLauncherRecentsList.T.f84920a.I.f84799t = true;
        appBrandLauncherRecentsList.f84787y.notifyItemMoved(i16, i17);
    }
}
