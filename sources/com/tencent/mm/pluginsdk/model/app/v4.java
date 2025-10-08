package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes15.dex */
public class v4 implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f178876a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f178877b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f178878c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f178879d;

    /* renamed from: e, reason: collision with root package name */
    public final u4 f178880e;

    public v4(u4 u4Var) {
        this.f178880e = u4Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        u4 u4Var;
        this.f178878c = true;
        this.f178877b = z16;
        if (!this.f178879d || (u4Var = this.f178880e) == null) {
            return;
        }
        u4Var.a(this.f178876a, z16);
    }

    public void b(boolean z16) {
        u4 u4Var;
        this.f178876a = z16;
        this.f178879d = true;
        if (!this.f178878c || (u4Var = this.f178880e) == null) {
            return;
        }
        u4Var.a(z16, this.f178877b);
    }
}
