package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class h6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f177089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f177091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f177092g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f177093h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f177094i;

    public h6(gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, String str, long j16, int i16, float f16) {
        this.f177089d = mVar;
        this.f177090e = vVar;
        this.f177091f = str;
        this.f177092g = j16;
        this.f177093h = i16;
        this.f177094i = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        if (this.f177089d == null || (vVar = this.f177090e) == null || !vVar.c().f(42)) {
            return;
        }
        this.f177089d.A(this.f177091f, this.f177092g, this.f177093h, this.f177094i);
    }
}
