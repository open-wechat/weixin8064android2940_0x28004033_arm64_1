package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes6.dex */
public class e5 implements vt2.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172270a;

    public e5(j4 j4Var, q5 q5Var) {
        this.f172270a = q5Var;
    }

    @Override // vt2.i1
    public void a(String str) {
        this.f172270a.a(str, null);
    }

    @Override // vt2.i1
    public void onCancel() {
        this.f172270a.a("cancel", null);
    }

    @Override // vt2.i1
    public void onSuccess() {
        this.f172270a.a(null, null);
    }
}
