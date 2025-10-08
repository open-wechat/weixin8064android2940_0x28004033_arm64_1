package com.tencent.mm.plugin.remittance.ui;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.tencent.mm.ui.lk;
import wq4.g86;
import wq4.jh5;
import wq4.ko;
import wq4.z76;

/* loaded from: classes4.dex */
public final class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g86 f148338d;

    /* renamed from: e */
    public final /* synthetic */ l2 f148339e;

    /* renamed from: f */
    public final /* synthetic */ ko f148340f;

    /* renamed from: g */
    public final /* synthetic */ f3 f148341g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148342h;

    public c3(g86 g86Var, l2 l2Var, ko koVar, f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148338d = g86Var;
        this.f148339e = l2Var;
        this.f148340f = koVar;
        this.f148341g = f3Var;
        this.f148342h = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g86 g86Var = this.f148338d;
        if (g86Var != null) {
            l2 l2Var = this.f148339e;
            l2Var.f148487n.setVisibility(0);
            if (g86Var.f399719d.size() > 0) {
                z76 z76Var = new z76();
                z76Var.f415806f = "\u2060";
                z76Var.f415804d = ((z76) g86Var.f399719d.get(0)).f415804d;
                z76Var.f415807g = ((z76) g86Var.f399719d.get(0)).f415807g;
                g86Var.f399719d.add(z76Var);
            }
            TextView textView = l2Var.f148487n;
            Drawable drawable = l2Var.f148488o.getDrawable();
            ko koVar = this.f148340f;
            jh5 jh5Var = koVar.f403296e;
            String str = koVar.f403299h;
            b3 b3Var = new b3(this.f148341g, this.f148342h);
            Boolean bool = Boolean.TRUE;
            if (com.tencent.mm.plugin.wallet_core.utils.y1.m(g86Var)) {
                textView.setClickable(true);
                textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(textView.getContext()));
            }
            if (jh5Var != null) {
                textView.setOnTouchListener(new com.tencent.mm.plugin.wallet_core.utils.o1());
            }
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) com.tencent.mm.plugin.wallet_core.utils.y1.f(textView.getContext(), g86Var, b3Var, bool);
            if (drawable != null) {
                int iQ = (int) (is4.a.q(textView.getContext()) * 16.0f);
                drawable.setBounds(0, 0, lk.a(textView.getContext(), iQ), lk.a(textView.getContext(), iQ));
                j jVar = new j(drawable);
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = " ";
                }
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.setSpan(jVar, spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.utils.p1(b3Var, jh5Var), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            }
            textView.setText(spannableStringBuilder);
        }
    }
}
