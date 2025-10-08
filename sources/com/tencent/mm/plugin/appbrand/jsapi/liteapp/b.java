package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import i40.s;
import yr.b4;

/* loaded from: classes8.dex */
public final class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f76713a;

    public b(t tVar) {
        this.f76713a = tVar;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        ((t51.s) ((b4) n0.c(b4.class))).aa(this.f76713a.getAppId(), new a(liteAppView));
        m2.j("MicroMsg.JsApiInsertLiteAppView", "startLiteAppView success", null);
    }

    @Override // i40.s
    public void fail() {
        m2.e("MicroMsg.JsApiInsertLiteAppView", "startLiteAppView fail", null);
    }
}
