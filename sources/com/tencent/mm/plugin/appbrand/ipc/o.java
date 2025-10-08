package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class o implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyTransparentUIProcessTask f74012a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74013b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyTransparentUI f74014c;

    public o(AppBrandProxyTransparentUI appBrandProxyTransparentUI, AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask, String str) {
        this.f74014c = appBrandProxyTransparentUI;
        this.f74012a = appBrandProxyTransparentUIProcessTask;
        this.f74013b = str;
    }

    public void a() {
        m2.j("MicroMsg.AppBrandProxyTransparentUI", "onResult", null);
        Intent intent = new Intent();
        intent.putExtra("task_object", this.f74012a);
        intent.putExtra("task_id", this.f74013b);
        AppBrandProxyTransparentUI appBrandProxyTransparentUI = this.f74014c;
        appBrandProxyTransparentUI.setResult(-1, intent);
        appBrandProxyTransparentUI.finish();
    }
}
