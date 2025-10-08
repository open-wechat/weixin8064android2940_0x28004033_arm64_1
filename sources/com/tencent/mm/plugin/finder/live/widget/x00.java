package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.qx2;

/* loaded from: classes3.dex */
public final class x00 {

    /* renamed from: a, reason: collision with root package name */
    public final b00 f113583a = new b00();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k20 f113584b;

    public x00(k20 k20Var) {
        this.f113584b = k20Var;
    }

    public final CharSequence a(int i16, int i17) throws Resources.NotFoundException {
        k20 k20Var = this.f113584b;
        String string = k20Var.f112262a.getContext().getString(i16, Integer.valueOf(i17));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        int I = wk5.n0.I(string, String.valueOf(i17), 0, false, 6, null);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = k20Var.f112262a.getContext();
        String strSubstring = string.substring(0, I);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(I, string.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        Context context2 = k20Var.f112262a.getContext();
        TextView textView = k20Var.f112265d;
        Drawable drawableE = com.tencent.mm.ui.gk.e(context2, R.raw.coin_icon, textView != null ? textView.getCurrentTextColor() : -1);
        drawableE.setBounds(0, 0, is4.a.f(k20Var.f112262a.getContext(), R.dimen.f36506cn), is4.a.f(k20Var.f112262a.getContext(), R.dimen.f36506cn));
        ((w90.e) xVar).getClass();
        return com.tencent.mm.pluginsdk.ui.span.a0.b(context, strSubstring, strSubstring2, drawableE, true, false);
    }

    public final void b(qx2 qx2Var, Runnable runnable, boolean z16) {
        k20 k20Var = this.f113584b;
        TextView textView = k20Var.f112268g;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = k20Var.f112269h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = k20Var.f112268g;
        if (textView3 != null) {
            textView3.setText(k20Var.f112262a.getContext().getString(R.string.czv));
        }
        TextView textView4 = k20Var.f112265d;
        if (textView4 != null) {
            textView4.setText(a(z16 ? R.string.czw : R.string.czx, qx2Var.getInteger(11)));
        }
        k20 k20Var2 = this.f113584b;
        v00 v00Var = new v00(k20Var2, this, qx2Var, z16, runnable);
        TextView textView5 = k20Var2.f112268g;
        if (textView5 != null) {
            textView5.setOnClickListener(new t00(k20Var2, qx2Var, v00Var));
        }
    }

    public final void c(boolean z16, qx2 qx2Var) {
        Context context;
        k20 k20Var = this.f113584b;
        TextView textView = k20Var.f112268g;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = k20Var.f112269h;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (z16) {
            TextView textView3 = k20Var.f112265d;
            if (textView3 == null) {
                return;
            }
            textView3.setText(a(R.string.czx, qx2Var.getInteger(11)));
            return;
        }
        TextView textView4 = k20Var.f112265d;
        if (textView4 != null) {
            textView4.setText(a(R.string.czw, qx2Var.getInteger(11)));
        }
        TextView textView5 = k20Var.f112269h;
        if (textView5 == null) {
            return;
        }
        textView5.setText((textView5 == null || (context = textView5.getContext()) == null) ? null : context.getString(R.string.cz_));
    }

    public final void d(qx2 qx2Var, Runnable runnable) {
        k20 k20Var = this.f113584b;
        TextView textView = k20Var.f112268g;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = k20Var.f112269h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = k20Var.f112268g;
        if (textView3 != null) {
            textView3.setText(k20Var.f112262a.getContext().getString(R.string.czr));
        }
        TextView textView4 = k20Var.f112265d;
        if (textView4 != null) {
            textView4.setText(a(R.string.czx, qx2Var.getInteger(11)));
        }
        TextView textView5 = k20Var.f112268g;
        if (textView5 != null) {
            textView5.setOnClickListener(new w00(k20Var, runnable));
        }
    }
}
