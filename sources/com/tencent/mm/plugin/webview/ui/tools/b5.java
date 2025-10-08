package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class b5 implements com.tencent.mm.pluginsdk.ui.tools.b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4 f173899a;

    public b5(z4 z4Var) {
        this.f173899a = z4Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "share image to friend fail, imgPath is null", null);
        } else {
            z4.f(this.f173899a, str);
        }
    }
}
