package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.widget.TextView;

/* loaded from: classes6.dex */
public class h2 implements lc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f189579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bu0.g0 f189580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChatFooterCustom f189581c;

    public h2(ChatFooterCustom chatFooterCustom, TextView textView, bu0.g0 g0Var) {
        this.f189581c = chatFooterCustom;
        this.f189579a = textView;
        this.f189580b = g0Var;
    }

    @Override // com.tencent.mm.ui.chatting.lc
    public void a(boolean z16, String str) {
        TextView textView = this.f189579a;
        if (textView == null) {
            return;
        }
        if (z16) {
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new g2(this), 500L);
            return;
        }
        bu0.g0 g0Var = this.f189580b;
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "dont setReddotText:%s", g0Var.f17830d);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f189581c.getContext();
        String str2 = g0Var.f17829c;
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
    }
}
