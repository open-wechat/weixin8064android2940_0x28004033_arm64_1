package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f84990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84991e;

    public t(AppBrandAuthorizeUI appBrandAuthorizeUI, wq4.ya yaVar) {
        this.f84991e = appBrandAuthorizeUI;
        this.f84990d = yaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84991e;
        appBrandAuthorizeUI.j7(appBrandAuthorizeUI.f84089r, this.f84990d);
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
    }
}
