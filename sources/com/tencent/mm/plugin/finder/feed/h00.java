package com.tencent.mm.plugin.finder.feed;

import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class h00 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i00 f101009a;

    public h00(i00 i00Var) {
        this.f101009a = i00Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SpannableString spannableStringI;
        kotlin.jvm.internal.o.g(view, "view");
        i00 i00Var = this.f101009a;
        if (i00Var.f101171s == null) {
            return;
        }
        oh5.g gVar = i00Var.B;
        if (z16) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((TextView) value).setVisibility(8);
            return;
        }
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((TextView) value2).setVisibility(0);
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        TextView textView = (TextView) value3;
        boolean zX = wk5.i0.x(i00Var.G, "#", false, 2, null);
        MMActivity mMActivity = i00Var.f101159d;
        if (zX) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = i00Var.G;
            ((w90.e) xVar).getClass();
            spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(mMActivity, str);
        } else {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = "#" + i00Var.G;
            ((w90.e) xVar2).getClass();
            spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(mMActivity, str2);
        }
        textView.setText(spannableStringI);
    }
}
