package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.pluginsdk.model.app.t4;

/* loaded from: classes15.dex */
public class e1 implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f74490a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f74491b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f74492c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f74493d;

    /* renamed from: e, reason: collision with root package name */
    public final d1 f74494e;

    public e1(d1 d1Var) {
        this.f74494e = d1Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        d1 d1Var;
        this.f74492c = true;
        this.f74491b = z16;
        if (!this.f74493d || (d1Var = this.f74494e) == null) {
            return;
        }
        d1Var.a(this.f74490a, z16);
    }

    public void b(boolean z16) {
        d1 d1Var;
        this.f74490a = z16;
        this.f74493d = true;
        if (!this.f74492c || (d1Var = this.f74494e) == null) {
            return;
        }
        d1Var.a(z16, this.f74491b);
    }
}
