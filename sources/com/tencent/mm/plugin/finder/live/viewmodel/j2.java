package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.xweb.WebView;

/* loaded from: classes.dex */
public final class j2 extends com.tencent.xweb.s0 {

    /* renamed from: a */
    public final /* synthetic */ k2 f110705a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f110706b;

    public j2(k2 k2Var, AppCompatActivity appCompatActivity) {
        this.f110705a = k2Var;
        this.f110706b = appCompatActivity;
    }

    @Override // com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        TextView textView;
        k2 k2Var = this.f110705a;
        com.tencent.mm.sdk.platformtools.m2.j(k2Var.f110721d, "onReceivedTitle title:" + str + ' ' + this.f110706b, null);
        if ((str == null || str.length() == 0) || kotlin.jvm.internal.o.b(k2Var.f110723f, str)) {
            return;
        }
        ((xb0.f3) ((yb0.w2) bv4.n0.c(yb0.w2.class))).getClass();
        if (com.tencent.mm.plugin.webview.luggage.util.g.d(str) || wk5.i0.w(str, "about:blank", false) || (textView = k2Var.f110727m) == null) {
            return;
        }
        textView.setText(str);
    }
}
