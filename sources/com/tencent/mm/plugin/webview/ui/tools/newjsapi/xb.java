package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class xb implements o60.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yb f176517b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f176518c;

    public xb(com.tencent.mm.ipcinvoker.r rVar, yb ybVar, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f176516a = rVar;
        this.f176517b = ybVar;
        this.f176518c = r3Var;
    }

    @Override // o60.f0
    public final void onResult(boolean z16, String str, String str2) {
        String str3;
        if (z16) {
            str3 = "ok";
        } else {
            str3 = "fail_" + str;
        }
        com.tencent.mm.ipcinvoker.r rVar = this.f176516a;
        if (rVar != null) {
            rVar.a(this.f176517b.a(str3, str2));
        }
        this.f176518c.dismiss();
    }
}
