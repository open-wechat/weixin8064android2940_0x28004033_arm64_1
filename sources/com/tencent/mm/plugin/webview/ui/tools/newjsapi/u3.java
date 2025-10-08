package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f176424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f176425f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f176426g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176427h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f176428i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f176429m;

    public u3(gj4.j jVar, String str, int i16, int i17, gj4.y2 y2Var, String str2, boolean z16) {
        this.f176423d = jVar;
        this.f176424e = str;
        this.f176425f = i16;
        this.f176426g = i17;
        this.f176427h = y2Var;
        this.f176428i = str2;
        this.f176429m = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.j jVar = this.f176423d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(jVar.f247396a, 1, true);
        gj4.j jVar2 = this.f176423d;
        i1Var.f198461i = new o3(jVar2);
        i1Var.f198469q = new s3(this.f176425f, this.f176426g, jVar2, this.f176427h, this.f176428i, this.f176429m);
        i1Var.q(this.f176424e, 17, 0);
        i1Var.f198453d = new t3(jVar, this.f176427h);
        i1Var.u();
    }
}
