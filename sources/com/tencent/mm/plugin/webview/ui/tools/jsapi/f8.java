package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes15.dex */
public class f8 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f174999a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f175000b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f175001c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f175002d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f175003e;

    /* renamed from: f, reason: collision with root package name */
    public final e8 f175004f;

    public f8(e8 e8Var) {
        this.f175004f = e8Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        e8 e8Var;
        this.f175002d = true;
        this.f175000b = z16;
        this.f175001c = z17;
        if (!this.f175003e || (e8Var = this.f175004f) == null) {
            return;
        }
        ((t1) e8Var).a(this.f174999a, z16, z17);
    }

    public void b(boolean z16) {
        e8 e8Var;
        this.f174999a = z16;
        this.f175003e = true;
        if (!this.f175002d || (e8Var = this.f175004f) == null) {
            return;
        }
        ((t1) e8Var).a(z16, this.f175000b, this.f175001c);
    }
}
