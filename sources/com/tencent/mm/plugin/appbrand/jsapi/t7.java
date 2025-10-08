package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class t7 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f78556a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f78557b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f78558c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f78559d;

    /* renamed from: e, reason: collision with root package name */
    public final s7 f78560e;

    public t7(s7 s7Var) {
        this.f78560e = s7Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        s7 s7Var;
        this.f78558c = true;
        this.f78557b = z16;
        if (!this.f78559d || (s7Var = this.f78560e) == null) {
            return;
        }
        s7Var.a(this.f78556a, z16);
    }
}
