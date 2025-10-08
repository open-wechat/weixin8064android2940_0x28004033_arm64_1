package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.p8;

/* loaded from: classes13.dex */
public final class m5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f177248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f177249e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f177250f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f177251g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f177252h;

    public m5(y5 y5Var, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f177248d = y5Var;
        this.f177249e = i16;
        this.f177250f = i17;
        this.f177251g = str;
        this.f177252h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.m mVar;
        y5 y5Var = this.f177248d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = y5Var.getWebView().I2;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (y5Var.getWeakThis$plugin_webview_release().get() != null) {
            y5 y5Var2 = y5Var.getWeakThis$plugin_webview_release().get();
            kotlin.jvm.internal.o.e(y5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.widget.MPWriteCommentLayout");
            y5 y5Var3 = y5Var2;
            com.tencent.mm.modelbase.o rr5 = this.f177252h;
            kotlin.jvm.internal.o.f(rr5, "$rr");
            int i16 = this.f177250f;
            if (i16 != 0) {
                String str = this.f177251g;
                if (!x8.K0(str)) {
                    tw4.e1.x(y5Var3.getContext(), str, "", y5Var3.getContext().getString(R.string.f46478x1), null);
                    return;
                }
            }
            com.tencent.mm.protobuf.f fVar = rr5.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AppMsgLikeCommentReq");
            p8 p8Var = (p8) fVar;
            if (this.f177249e == 0 && i16 == 0) {
                int i17 = p8Var.f407176h;
                WebViewUI webViewUI = y5Var3.f177445u;
                if (i17 != 1) {
                    if (i17 == 2 && (mVar = webViewUI.f173806x0) != null) {
                        mVar.Q("praiseComment", p8Var.f407173e, "", p8Var.f407177i, p8Var.f407175g);
                        return;
                    }
                    return;
                }
                gj4.m mVar2 = webViewUI.f173806x0;
                if (mVar2 != null) {
                    mVar2.Q("praiseComment", p8Var.f407173e, "", 0, p8Var.f407175g);
                }
            }
        }
    }
}
