package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public class e2 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.age;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, sf2.m0 item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.omi);
        TextView textView2 = (TextView) holder.n(R.id.omh);
        TextView textView3 = (TextView) holder.n(R.id.q1i);
        TextView textView4 = (TextView) holder.n(R.id.sak);
        TextView textView5 = (TextView) holder.n(R.id.hob);
        gf5.f7 f7Var = item.f355462d;
        textView.setText(f7Var.f239854f);
        Object[] objArr = {Integer.valueOf(f7Var.E)};
        Context context = holder.f20431e;
        textView2.setText(context.getString(R.string.def, objArr));
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        long j16 = f7Var.S.f398186d;
        ((f12.a1) qaVar).getClass();
        md2.k4 k4Var = md2.k4.f304092a;
        textView4.setText(context.getString(R.string.dee, k4Var.T(j16, 4)));
        dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
        long j17 = f7Var.S.f398187e;
        ((f12.a1) qaVar2).getClass();
        textView5.setText(context.getString(R.string.dee, k4Var.T(j17, 4)));
        if (textView3 != null) {
            int i18 = f7Var.f239856h;
            if ((i18 & 4) == 4 || (i18 & 8) == 8) {
                textView3.setText(R.string.f45978i6);
                return;
            }
            if (!((f7Var.f239857i & 512) == 512)) {
                textView3.setText("");
                return;
            }
            Context context2 = textView3.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String str = String.format("[wecoin]%d", Arrays.copyOf(new Object[]{Integer.valueOf(f7Var.f239866u)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            SpannableString spannableString = new SpannableString(str.concat(""));
            int I = wk5.n0.I(spannableString, "[wecoin]", 0, false, 6, null);
            int intrinsicWidth = context2.getResources().getDrawable(R.raw.wecoin_balance_icons).getIntrinsicWidth();
            int iH = is4.a.h(context2, R.dimen.f36506cn);
            Drawable drawableE = fv4.a.e(context2.getResources(), R.raw.wecoin_balance_icons, (iH * 1.0f) / intrinsicWidth);
            drawableE.setColorFilter(new PorterDuffColorFilter(context2.getColor(R.color.aaq), PorterDuff.Mode.SRC_ATOP));
            drawableE.setBounds(0, 0, iH, iH);
            spannableString.setSpan(new d2(drawableE), I, I + 8, 17);
            textView3.setText(spannableString);
        }
    }
}
