package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import android.os.Looper;

/* loaded from: classes8.dex */
public class f1 extends gt4.k implements com.tencent.mm.plugin.appbrand.jsapi.g0 {

    /* renamed from: g, reason: collision with root package name */
    public final c f76625g;

    /* renamed from: h, reason: collision with root package name */
    public final d f76626h;

    /* renamed from: i, reason: collision with root package name */
    public final cd1.b f76627i;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f76628m;

    /* renamed from: n, reason: collision with root package name */
    public String f76629n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f76630o;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f76631p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f76632q;

    /* renamed from: r, reason: collision with root package name */
    public e1 f76633r;

    /* renamed from: s, reason: collision with root package name */
    public final gt4.c f76634s;

    /* renamed from: t, reason: collision with root package name */
    public final gt4.c f76635t;

    /* renamed from: u, reason: collision with root package name */
    public final gt4.c f76636u;

    public f1(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super("RuntimeLocationUpdateStateManager[" + lVar.getAppId() + "]", Looper.getMainLooper());
        this.f76627i = new a1(this);
        this.f76630o = false;
        this.f76631p = false;
        this.f76632q = false;
        b1 b1Var = new b1(this);
        this.f76634s = b1Var;
        c1 c1Var = new c1(this);
        this.f76635t = c1Var;
        d1 d1Var = new d1(this);
        this.f76636u = d1Var;
        this.f76625g = new c(lVar);
        this.f76626h = new d(lVar);
        b(b1Var);
        b(c1Var);
        b(d1Var);
        m(b1Var);
    }
}
