package com.tencent.mm.plugin.webview.webcompt;

import qo4.i2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class k0 {

    /* renamed from: a */
    public final int f177649a;

    /* renamed from: b */
    public final zr3 f177650b;

    /* renamed from: c */
    public final f1 f177651c;

    /* renamed from: d */
    public boolean f177652d;

    /* renamed from: e */
    public boolean f177653e;

    /* renamed from: f */
    public boolean f177654f;

    /* renamed from: g */
    public String f177655g;

    /* renamed from: h */
    public String f177656h;

    /* renamed from: i */
    public String f177657i;

    /* renamed from: j */
    public String f177658j;

    /* renamed from: k */
    public String f177659k;

    /* renamed from: l */
    public i2 f177660l;

    /* renamed from: m */
    public final r1 f177661m;

    public k0(l0 l0Var, int i16, zr3 webComptInfo, f1 webCompt) {
        kotlin.jvm.internal.o.g(webComptInfo, "webComptInfo");
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        this.f177649a = i16;
        this.f177650b = webComptInfo;
        this.f177651c = webCompt;
        this.f177655g = "";
        this.f177656h = "";
        this.f177657i = "";
        this.f177658j = "";
        this.f177659k = "";
        String name = webComptInfo.f416346d;
        kotlin.jvm.internal.o.f(name, "name");
        r1 r1Var = new r1(webCompt, name);
        this.f177661m = r1Var;
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) a()).addJavascriptInterface(r1Var, "__webcompt");
    }

    public final com.tencent.mm.plugin.appbrand.jsruntime.r a() {
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = h0.b(f1.f177608e).J0(this.f177649a);
        kotlin.jvm.internal.o.f(rVarJ0, "getJsContext(...)");
        return rVarJ0;
    }
}
