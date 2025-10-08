package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class h5 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a */
    public final /* synthetic */ z4 f174756a;

    public h5(z4 z4Var) {
        this.f174756a = z4Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        try {
            this.f174756a.f177527o.getController().A.favEditTag();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "favorite edittag fail, ex = " + e16.getMessage(), null);
        }
    }
}
