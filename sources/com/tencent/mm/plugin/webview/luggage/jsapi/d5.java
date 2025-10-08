package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes6.dex */
public class d5 implements vt2.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172267a;

    public d5(j4 j4Var, q5 q5Var) {
        this.f172267a = q5Var;
    }

    @Override // vt2.i1
    public void a(String str) {
        this.f172267a.a(str, null);
    }

    @Override // vt2.i1
    public void onCancel() {
        this.f172267a.a("cancel", null);
    }

    @Override // vt2.i1
    public void onSuccess() {
        this.f172267a.a(null, null);
    }
}
