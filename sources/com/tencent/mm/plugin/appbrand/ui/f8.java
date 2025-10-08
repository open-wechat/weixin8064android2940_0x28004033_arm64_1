package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;

/* loaded from: classes8.dex */
public class f8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f84480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandUI f84481e;

    public f8(AppBrandUI appBrandUI, Bundle bundle) {
        this.f84481e = appBrandUI;
        this.f84480d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandUI appBrandUI = this.f84481e;
        jc1.l.e(appBrandUI.S, "public:prepare", "\u7cfb\u7edf\u7ec4\u4ef6\u548cUI\u521d\u59cb\u5316");
        super/*com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity*/.onCreate(this.f84480d);
        jc1.l.g(appBrandUI.S);
    }
}
