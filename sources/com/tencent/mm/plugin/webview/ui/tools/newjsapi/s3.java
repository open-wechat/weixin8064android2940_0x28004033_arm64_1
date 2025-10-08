package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class s3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f176378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f176379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176380f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176381g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f176382h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f176383i;

    public s3(int i16, int i17, gj4.j jVar, gj4.y2 y2Var, String str, boolean z16) {
        this.f176378d = i16;
        this.f176379e = i17;
        this.f176380f = jVar;
        this.f176381g = y2Var;
        this.f176382h = str;
        this.f176383i = z16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        gj4.j jVar = this.f176380f;
        if (i16 != 0) {
            gj4.g gVar = jVar.f247399d;
            gj4.y2 y2Var = this.f176381g;
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail click error", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("deleteBizArticle confirmed, msgId=");
        int i17 = this.f176378d;
        sb6.append(i17);
        sb6.append(", idx=");
        sb6.append(this.f176379e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", sb6.toString(), null);
        Context context = jVar.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        int intExtra = ((WebViewUI) context).getIntent().getIntExtra("KProfileItemStatus", 0);
        Context context2 = jVar.f247396a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        int intExtra2 = ((WebViewUI) context2).getIntent().getIntExtra("KProfileDetailInfoSize", 0);
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(jVar.f247396a, "", "", true, true, r3.f176358d);
        com.tencent.wechat.iam.biz.e0 e0Var = com.tencent.wechat.iam.biz.e0.f203004b;
        int i18 = this.f176379e;
        e0Var.a(i17, i18, new q3(r3VarP, this.f176382h, i18, intExtra, intExtra2, this.f176383i, this.f176380f, this.f176381g));
    }
}
