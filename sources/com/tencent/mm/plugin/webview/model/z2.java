package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public final class z2 implements com.tencent.mm.model.gdpr.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f173166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f173167b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a3 f173168c;

    public z2(String str, b3 b3Var, a3 a3Var) {
        this.f173166a = str;
        this.f173167b = b3Var;
        this.f173168c = a3Var;
    }

    @Override // com.tencent.mm.model.gdpr.b
    public final void a(int i16) {
        iv4.a.b(true, new y2(i16, this.f173166a, this.f173167b, this.f173168c));
    }
}
