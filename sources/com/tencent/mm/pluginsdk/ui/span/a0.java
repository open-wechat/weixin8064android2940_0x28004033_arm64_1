package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class a0 {

    /* renamed from: a */
    public static final LinkedList f180718a = y.f180846d;

    /* renamed from: b */
    public static final Boolean[] f180719b = {null};

    /* renamed from: c */
    public static final x90.r f180720c = x90.x.f421566i1;

    public static CharSequence a(Context context, CharSequence charSequence, int i16) throws Resources.NotFoundException {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence);
        int length = charSequence.length();
        spannableStringBuilder.append((CharSequence) "\u00a0");
        Drawable drawable = context.getResources().getDrawable(i16);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        y45.n nVar = new y45.n(drawable, 1);
        nVar.f429887d = 0;
        spannableStringBuilder.setSpan(nVar, length, length + 1, 18);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b(Context context, CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z16, boolean z17) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence);
        int length = charSequence.length();
        int i16 = length + 1;
        if (z17) {
            spannableStringBuilder.append((CharSequence) "\u00a0\u00a0");
        } else {
            spannableStringBuilder.append((CharSequence) "\u00a0");
        }
        spannableStringBuilder.append((CharSequence) i(context, charSequence2));
        if (!z16) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        spannableStringBuilder.setSpan(new y45.n(drawable, 1), length, i16, 17);
        return spannableStringBuilder;
    }

    public static boolean c(int i16) {
        if (i16 != 2) {
        }
        jp1.q qVar = (jp1.q) bv4.n0.c(jp1.q.class);
        return qVar == null || !((m44.f) qVar).isTeenMode();
    }

    public static boolean d() {
        Boolean[] boolArr = f180719b;
        if (boolArr[0] == null) {
            synchronized (boolArr) {
                if (boolArr[0] == null) {
                    boolArr[0] = Boolean.valueOf(x8.P0(a3.f181960a));
                }
            }
        }
        return boolArr[0].booleanValue();
    }

    public static String e(String str) {
        if (x8.K0(str)) {
            return str;
        }
        h1 h1Var = new h1(a3.f181960a);
        h1Var.f180755i = false;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180762p = true;
        h1Var.f180763q = true;
        h1Var.f180764r = true;
        h1Var.f180771y = 1;
        h1Var.f180756j = false;
        h1Var.f180759m = false;
        h1Var.f180757k = false;
        h1Var.f180760n = false;
        h1Var.f180765s = false;
        h1Var.B = false;
        return h1Var.e(str, 0, false).toString();
    }

    public static void f(Spannable spannable) {
        for (ClickableSpan clickableSpan : (ClickableSpan[]) spannable.getSpans(0, spannable.length(), ClickableSpan.class)) {
            spannable.removeSpan(clickableSpan);
        }
    }

    public static void g(TextView textView, Spannable spannable) {
        textView.setOnTouchListener(new b0(spannable, textView));
    }

    public static SpannableString h(Context context, CharSequence charSequence, int i16, boolean z16) {
        h1 h1Var = new h1(context);
        h1Var.f180755i = false;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180762p = true;
        h1Var.f180763q = z16;
        h1Var.f180764r = true;
        h1Var.f180771y = 1;
        h1Var.f180756j = false;
        h1Var.f180759m = false;
        h1Var.f180757k = false;
        h1Var.f180760n = false;
        h1Var.B = false;
        return h1Var.e(charSequence, i16, true);
    }

    public static SpannableString i(Context context, CharSequence charSequence) {
        return m(context, charSequence, 0, true);
    }

    public static SpannableString j(Context context, CharSequence charSequence, float f16) {
        return m(context, charSequence, 0, true);
    }

    public static SpannableString k(Context context, boolean z16, CharSequence charSequence, int i16, int i17, Object obj, x90.r rVar, int i18, boolean z17) {
        h1 h1Var = new h1(context);
        h1Var.D = i18;
        h1Var.f180755i = z16;
        h1Var.f180751e = z16;
        h1Var.f180752f = z16;
        h1Var.f180754h = d() && z16;
        h1Var.f180771y = i17;
        h1Var.f180756j = z16;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.f180761o = c(i17) && z16;
        h1Var.H = obj;
        if (i17 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else {
            if (i17 == 2) {
                h1Var.f180757k = false;
                h1Var.f180760n = false;
                h1Var.D = i18 != -1 ? i18 : 2;
            }
        }
        if ((i17 == 1 || i17 == 4) && i18 == 10) {
            h1Var.f180764r = true;
        }
        if (rVar != null) {
            rVar.a(context, h1Var);
        }
        return h1Var.e(charSequence, i16, z17);
    }

    public static SpannableString l(Context context, CharSequence charSequence, int i16, int i17, Object obj, boolean z16) {
        h1 h1Var = new h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180754h = d();
        h1Var.f180764r = true;
        h1Var.f180771y = i17;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.H = obj;
        h1Var.f180770x = z16;
        if (i17 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i17 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        return h1Var.e(charSequence, i16, false);
    }

    public static SpannableString m(Context context, CharSequence charSequence, int i16, boolean z16) {
        h1 h1Var = new h1(context);
        h1Var.f180756j = false;
        h1Var.f180757k = false;
        h1Var.f180751e = false;
        h1Var.f180752f = false;
        h1Var.f180759m = false;
        h1Var.f180755i = false;
        h1Var.B = false;
        SpannableString spannableStringE = h1Var.e(charSequence, i16, z16);
        f(spannableStringE);
        return spannableStringE;
    }

    public static SpannableString n(Context context, CharSequence charSequence, float f16) {
        return m(context, charSequence, (int) f16, false);
    }

    public static SpannableString o(TextView textView, int i16, int i17, Object obj, x90.r rVar, boolean z16, boolean z17) {
        if (textView == null) {
            m2.e("MicroMsg.MMSpanManager", "spanForTextView, textView cannot be null!", null);
            return new SpannableString("");
        }
        Context context = textView.getContext();
        int textSize = (int) textView.getTextSize();
        h1 h1Var = new h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = z16;
        h1Var.f180754h = d();
        h1Var.f180771y = i16;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.f180761o = c(i16);
        h1Var.B = true;
        h1Var.H = obj;
        h1Var.g(textView);
        h1Var.D = i17;
        if (i16 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i16 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        if (rVar != null) {
            rVar.a(context, h1Var);
        }
        return h1Var.e(textView.getText(), textSize, z17);
    }

    public static SpannableString p(TextView textView, int i16, boolean z16, Object obj) {
        if (textView == null) {
            m2.e("MicroMsg.MMSpanManager", "spanForTextView, textView cannot be null!", null);
            return new SpannableString("");
        }
        Context context = textView.getContext();
        int textSize = (int) textView.getTextSize();
        h1 h1Var = new h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180762p = true;
        h1Var.f180764r = true;
        h1Var.f180771y = i16;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.g(textView);
        if (i16 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i16 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        if (obj != null) {
            h1Var.H = obj;
        }
        return h1Var.e(textView.getText(), textSize, z16);
    }

    public static SpannableString q(TextView textView, Object obj, x90.r rVar, int i16) {
        if (textView != null) {
            return r(textView.getContext(), textView, (int) textView.getTextSize(), obj, rVar, i16);
        }
        m2.e("MicroMsg.MMSpanManager", "spanForTextView, textView cannot be null!", null);
        return new SpannableString("");
    }

    public static SpannableString r(Context context, TextView textView, int i16, Object obj, x90.r rVar, int i17) {
        h1 h1Var = new h1(context);
        h1Var.f180755i = false;
        h1Var.f180751e = false;
        h1Var.f180752f = true;
        h1Var.f180754h = false;
        h1Var.f180756j = false;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.g(textView);
        h1Var.H = obj;
        h1Var.f180771y = 1;
        h1Var.f180757k = false;
        h1Var.f180760n = false;
        h1Var.D = i17;
        if (rVar != null) {
            rVar.a(context, h1Var);
        }
        return h1Var.e(textView.getText(), i16, false);
    }

    public static SpannableString s(Context context, CharSequence charSequence, int i16, int i17, Object obj, String str, int i18, x90.r rVar, boolean z16) {
        return t(context, charSequence, i16, i17, obj, str, i18, rVar, z16, true);
    }

    public static SpannableString t(Context context, CharSequence charSequence, int i16, int i17, Object obj, String str, int i18, x90.r rVar, boolean z16, boolean z17) {
        h1 h1VarW = w(context, z16, i17, obj, str);
        h1VarW.f180766t = z17;
        h1VarW.D = i18;
        if (rVar != null) {
            rVar.a(context, h1VarW);
        }
        return h1VarW.e(charSequence, i16, true);
    }

    public static SpannableString u(Context context, CharSequence charSequence, int i16, int i17, Object obj, String str, boolean z16) {
        return s(context, charSequence, i16, i17, obj, str, 0, null, z16);
    }

    public static void v(final Context context, List list, String str, List list2, Boolean bool, TextView textView, final boolean z16, final x90.s sVar) {
        String str2 = str;
        SpannableString spannableString = new SpannableString(str2);
        int i16 = 0;
        while (i16 < list2.size()) {
            String str3 = (String) list2.get(i16);
            int iIndexOf = str2.indexOf(str3);
            int length = str3.length() + iIndexOf;
            if (iIndexOf >= 0 && length <= str.length()) {
                spannableString.setSpan(new c0((String) list.get(i16), a3.f181960a.getResources().getColor(R.color.vo), a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2), bool.booleanValue(), new u() { // from class: com.tencent.mm.pluginsdk.ui.span.a0$$a
                    @Override // com.tencent.mm.pluginsdk.ui.span.u
                    public final void a(String str4) {
                        m2.j("MicroMsg.MMSpanManager", "click %s", str4);
                        Intent intent = new Intent();
                        intent.putExtra("rawUrl", str4);
                        if (z16) {
                            intent.putExtra("neverGetA8Key", true);
                        }
                        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                        x90.s sVar2 = sVar;
                        if (sVar2 != null) {
                            sVar2.a();
                        }
                    }
                }), iIndexOf, length, 17);
            }
            i16++;
            str2 = str;
        }
        if (textView != null) {
            textView.setText(spannableString);
            g(textView, spannableString);
        }
    }

    public static h1 w(Context context, boolean z16, int i16, Object obj, String str) {
        h1 h1Var = new h1(context);
        h1Var.f180755i = z16;
        h1Var.f180751e = z16;
        h1Var.f180752f = z16;
        h1Var.f180754h = d() && z16;
        h1Var.f180771y = i16;
        h1Var.f180756j = z16;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.g(null);
        h1Var.H = obj;
        h1Var.C = str;
        if (i16 == 1 || i16 == 4) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i16 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        if ("zh_CN".equals(k2.f(a3.f181960a))) {
            h1Var.f180758l = z16;
        }
        h1Var.f180761o = c(i16) && z16;
        if (obj instanceof Bundle) {
            h1Var.G = ((Bundle) obj).getBoolean("useChatTool", false);
        }
        Iterator it = x90.x.f421567j1.iterator();
        while (it.hasNext()) {
            ((x90.r) it.next()).a(context, h1Var);
        }
        return h1Var;
    }
}
