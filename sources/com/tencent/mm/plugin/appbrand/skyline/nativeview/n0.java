package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n0 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f83728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f83729e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.v f83730f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.x f83731g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r0 f83732h;

    public n0(int i16, h7 h7Var, com.tencent.mm.plugin.appbrand.jsapi.v vVar, com.tencent.mm.plugin.appbrand.jsapi.x xVar, r0 r0Var) {
        this.f83728d = i16;
        this.f83729e = h7Var;
        this.f83730f = vVar;
        this.f83731g = xVar;
        this.f83732h = r0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        StringBuilder sb6 = new StringBuilder("id:");
        int i16 = this.f83728d;
        sb6.append(i16);
        sb6.append(" onDestroy");
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
        h7 h7Var = this.f83729e;
        h7Var.n(this);
        h7Var.r(this.f83730f);
        h7Var.l(this.f83731g);
        r0 r0Var = this.f83732h;
        r0Var.f83747i = null;
        r0Var.f83745g = null;
        k0.f83707a.d(i16, "");
    }
}
