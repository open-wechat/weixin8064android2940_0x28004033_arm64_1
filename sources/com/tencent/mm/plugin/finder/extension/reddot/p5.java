package com.tencent.mm.plugin.finder.extension.reddot;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r5 f99984d;

    /* renamed from: e */
    public final /* synthetic */ StringBuilder f99985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(r5 r5Var, StringBuilder sb6) {
        super(0);
        this.f99984d = r5Var;
        this.f99985e = sb6;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        r5 r5Var = this.f99984d;
        LinearLayout linearLayout = r5Var.f100056g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        String str = r5Var.f100051b;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            TextView textView = new TextView(linearLayout.getContext());
            StringBuilder sb6 = this.f99985e;
            textView.setText(sb6);
            oj.o0(textView.getPaint(), 0.8f);
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.aj));
            textView.setTextSize(0, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.ja));
            textView.setBackgroundColor(Color.parseColor("#26000000"));
            textView.setVerticalScrollBarEnabled(true);
            textView.setMaxWidth((int) ((Number) ((oh5.n) r5Var.f100057h).getValue()).floatValue());
            oh5.g gVar = r5Var.f100063n;
            textView.setPadding(((Number) ((oh5.n) gVar).getValue()).intValue(), ((Number) ((oh5.n) gVar).getValue()).intValue(), 0, ((Number) ((oh5.n) gVar).getValue()).intValue());
            textView.setClickable(false);
            textView.setFocusable(false);
            textView.setEnabled(false);
            textView.setImportantForAccessibility(2);
            LinearLayout linearLayout2 = r5Var.f100056g;
            if (linearLayout2 != null) {
                linearLayout2.addView(textView);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "update msg=" + ((Object) sb6) + '!', null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "update rootLL is null!", null);
        }
        return f0Var2;
    }
}
