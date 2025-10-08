package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class h1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandCheckWxaShortLinkUI f84529d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f84530e;

    public h1(AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI, WeakReference weakReference) {
        this.f84529d = appBrandCheckWxaShortLinkUI;
        this.f84530e = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "check short link timeout", null);
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI = this.f84529d;
        appBrandCheckWxaShortLinkUI.f84109g.set(true);
        tw4.u7.makeText(appBrandCheckWxaShortLinkUI, appBrandCheckWxaShortLinkUI.getContext().getString(R.string.a51), 1).show();
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI2 = (AppBrandCheckWxaShortLinkUI) this.f84530e.get();
        if (appBrandCheckWxaShortLinkUI2 != null) {
            appBrandCheckWxaShortLinkUI2.finish();
        }
    }
}
