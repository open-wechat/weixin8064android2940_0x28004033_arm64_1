package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;

/* loaded from: classes8.dex */
public final class d implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandJsApiPayUtils$ProxyMMActivityResultTask f77721a;

    public d(AppBrandJsApiPayUtils$ProxyMMActivityResultTask appBrandJsApiPayUtils$ProxyMMActivityResultTask) {
        this.f77721a = appBrandJsApiPayUtils$ProxyMMActivityResultTask;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        AppBrandJsApiPayUtils$ProxyMMActivityResultTask appBrandJsApiPayUtils$ProxyMMActivityResultTask = this.f77721a;
        appBrandJsApiPayUtils$ProxyMMActivityResultTask.getActivityContext().setResult(i17, intent);
        appBrandJsApiPayUtils$ProxyMMActivityResultTask.finishProcess(null);
        appBrandJsApiPayUtils$ProxyMMActivityResultTask.mHasActivityResult = true;
        return true;
    }
}
