package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.widget.TextView;
import wq4.wi;

/* loaded from: classes13.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f177188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k5 f177189e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wi f177190f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(b5 b5Var, k5 k5Var, wi wiVar) {
        super(1);
        this.f177188d = b5Var;
        this.f177189e = k5Var;
        this.f177190f = wiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        b5 b5Var = this.f177188d;
        if (iIntValue == 0) {
            b5Var.f176949c.setVisibility(0);
            b5Var.f176953g.setVisibility(8);
            return Boolean.FALSE;
        }
        b5Var.f176949c.setVisibility(8);
        b5Var.f176950d.setVisibility(8);
        b5Var.f176951e.setVisibility(8);
        b5Var.f176948b.setVisibility(8);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f177189e.f177204d;
        String str = this.f177190f.f413427g;
        TextView textView = b5Var.f176947a;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        b5Var.f176953g.setVisibility(0);
        b5Var.f176954h.setVisibility(8);
        b5Var.f176952f.setVisibility(8);
        return Boolean.TRUE;
    }
}
