package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f84963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84964e;

    public s(AppBrandAuthorizeUI appBrandAuthorizeUI, wq4.ya yaVar) {
        this.f84964e = appBrandAuthorizeUI;
        this.f84963d = yaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84964e;
        appBrandAuthorizeUI.i7(appBrandAuthorizeUI.f84088q, this.f84963d);
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
    }
}
