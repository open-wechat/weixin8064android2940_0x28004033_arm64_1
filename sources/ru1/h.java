package ru1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Arrays;
import rg0.j1;
import s65.c1;
import wk5.n0;

/* loaded from: classes9.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        if (i.f349662b == -1) {
            i.f349662b = j1.u().d().r(y2.USERINFO_EMOJI_STORE_FIRST_CLICK_WECOIN_PAY_BUTTON_INT, 0);
        }
        return i.f349662b == 0;
    }

    public final o3 b(Context mContext) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        o3 o3Var = new o3(mContext, 2, 0);
        LinearLayout linearLayout = new LinearLayout(mContext);
        linearLayout.setOrientation(1);
        String string = mContext.getResources().getString(R.string.c0q);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView = new TextView(mContext);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(textView.getLayoutParams());
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = is4.a.f(mContext, R.dimen.db);
        layoutParams.bottomMargin = is4.a.f(mContext, R.dimen.cz);
        textView.setTextColor(is4.a.d(mContext, R.color.fa));
        textView.setTextSize(1, 17.0f);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(string);
        textView.setLayoutParams(layoutParams);
        String string2 = mContext.getResources().getString(R.string.c0p);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        TextView textView2 = new TextView(mContext);
        linearLayout.addView(textView2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(textView2.getLayoutParams());
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        layoutParams2.bottomMargin = is4.a.f(mContext, R.dimen.dv);
        textView2.setTextColor(is4.a.d(mContext, R.color.ji));
        textView2.setTextSize(1, 17.0f);
        textView2.setText(string2);
        textView2.setLayoutParams(layoutParams2);
        o3Var.j(linearLayout);
        o3Var.w(mContext.getResources().getString(R.string.c0o));
        o3Var.v(1);
        o3Var.F = new f(o3Var);
        return o3Var;
    }

    public final String c(String str) {
        if (str == null || kotlin.jvm.internal.o.b(str, "")) {
            return "";
        }
        try {
            String str2 = new DecimalFormat("#.#").format(Double.parseDouble(str));
            kotlin.jvm.internal.o.d(str2);
            return str2;
        } catch (NumberFormatException unused) {
            m2.e("MicroMsg.EmojiWecoinTool", "formatOriginPrice error, priceNum:".concat(str), null);
            return str;
        }
    }

    public final CharSequence d(Context context, int i16, String suffix, int i17) throws Resources.NotFoundException, IOException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        String string = context.getString(R.string.c0l);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        SpannableString spannableString = new SpannableString(str.concat(suffix));
        String string2 = context.getString(R.string.c0k);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        int I = n0.I(spannableString, string2, 0, false, 6, null);
        int intrinsicWidth = context.getResources().getDrawable(R.raw.wecoin_balance_icons).getIntrinsicWidth();
        int iH = is4.a.h(context, R.dimen.cn);
        Drawable drawableE = fv4.a.e(context.getResources(), R.raw.wecoin_balance_icons, (iH * 1.0f) / intrinsicWidth);
        drawableE.setColorFilter(new PorterDuffColorFilter(i17, PorterDuff.Mode.SRC_ATOP));
        drawableE.setBounds(0, 0, iH, iH);
        spannableString.setSpan(new c1(drawableE), I, string2.length() + I, 17);
        return spannableString;
    }

    public final void e(boolean z16) {
        if (a3.q() && j1.a()) {
            i.f349662b = z16 ? 1 : 0;
            j1.u().d().x(y2.USERINFO_EMOJI_STORE_FIRST_CLICK_WECOIN_PAY_BUTTON_INT, Integer.valueOf(i.f349662b));
        }
    }
}
