package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes15.dex */
public class e7 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f76038a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f76039b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f76040c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f76041d;

    /* renamed from: e, reason: collision with root package name */
    public final d7 f76042e;

    public e7(d7 d7Var) {
        this.f76042e = d7Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        d7 d7Var;
        this.f76040c = true;
        this.f76039b = z16;
        if (!this.f76041d || (d7Var = this.f76042e) == null) {
            return;
        }
        d7Var.a(this.f76038a, z16);
    }

    public void b(boolean z16) {
        d7 d7Var;
        this.f76038a = z16;
        this.f76041d = true;
        if (!this.f76040c || (d7Var = this.f76042e) == null) {
            return;
        }
        d7Var.a(z16, this.f76039b);
    }
}
