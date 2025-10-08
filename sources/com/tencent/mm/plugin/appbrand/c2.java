package com.tencent.mm.plugin.appbrand;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f72605d;

    public c2(AppBrandRuntime appBrandRuntime) {
        this.f72605d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        AppBrandRuntime appBrandRuntime = this.f72605d;
        appBrandRuntime.f70476q = appBrandRuntime.C();
        this.f72605d.f70476q.setOnReadyListener(new c2$$a(this));
        this.f72605d.f70476q.setPageDidPushInCallback(new c2$$b(this));
        we weVar = we.AppBrandPageContainer;
        AppBrandRuntime appBrandRuntime2 = this.f72605d;
        weVar.a(appBrandRuntime2, appBrandRuntime2.f70476q);
        this.f72605d.f70476q.v(this.f72605d.f70472o.f72853i);
    }
}
