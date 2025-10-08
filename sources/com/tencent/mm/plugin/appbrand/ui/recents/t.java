package com.tencent.mm.plugin.appbrand.ui.recents;

import androidx.recyclerview.widget.h2;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;

/* loaded from: classes8.dex */
public class t implements h2 {

    /* renamed from: a */
    public final /* synthetic */ u f84923a;

    public t(u uVar) {
        this.f84923a = uVar;
    }

    @Override // androidx.recyclerview.widget.h2
    public void a() {
        u uVar = this.f84923a;
        uVar.f84928a.I.J(this);
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = uVar.f84928a;
        ThreeDotsLoadingView threeDotsLoadingView = appBrandLauncherRecentsList.H.f84847b;
        if (threeDotsLoadingView != null && threeDotsLoadingView.isShown()) {
            AppBrandLauncherRecentsList.Y(appBrandLauncherRecentsList);
        }
    }
}
