package w90;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import bv4.w;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.c0;
import com.tencent.mm.pluginsdk.ui.span.h1;
import com.tencent.mm.pluginsdk.ui.span.s;
import com.tencent.mm.pluginsdk.ui.span.t;
import com.tencent.mm.pluginsdk.ui.span.v;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.pluginsdk.ui.span.z0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import x90.r;
import x90.u;
import x90.x;
import y45.n;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w implements x, u {
    public SpannableString Ba(Context context, CharSequence charSequence) {
        return a0.i(context, charSequence);
    }

    public SpannableString Ca(Context context, CharSequence charSequence, float f16) {
        return a0.j(context, charSequence, f16);
    }

    public SpannableString Fa(Context context, CharSequence charSequence, float f16, int i16) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180756j = false;
        h1Var.f180757k = false;
        h1Var.f180751e = false;
        h1Var.f180752f = false;
        h1Var.f180759m = false;
        h1Var.f180771y = i16;
        h1Var.f180755i = false;
        h1Var.B = false;
        SpannableString spannableStringE = h1Var.e(charSequence, 0, true);
        a0.f(spannableStringE);
        return spannableStringE;
    }

    public SpannableString Ia(Context context, CharSequence charSequence, int i16) {
        return a0.m(context, charSequence, 0, true);
    }

    public SpannableString Ka(Context context, CharSequence charSequence, boolean z16) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180756j = false;
        h1Var.f180757k = false;
        h1Var.f180751e = false;
        h1Var.f180752f = false;
        h1Var.f180759m = false;
        h1Var.f180755i = false;
        h1Var.B = false;
        h1Var.f180766t = z16;
        SpannableString spannableStringE = h1Var.e(charSequence, 0, true);
        a0.f(spannableStringE);
        return spannableStringE;
    }

    public SpannableString Ma(Context context, CharSequence charSequence, int i16, int i17, Object obj, r rVar) {
        return a0.k(context, true, charSequence, i16, i17, obj, rVar, -1, true);
    }

    public SpannableString Na(Context context, CharSequence charSequence, int i16, int i17, Object obj) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180754h = a0.d();
        h1Var.f180764r = true;
        h1Var.f180771y = i17;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.H = obj;
        if (i17 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i17 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        return h1Var.e(charSequence, i16, true);
    }

    public SpannableString Pa(Context context, CharSequence charSequence, int i16, int i17, Object obj) {
        return a0.l(context, charSequence, i16, i17, obj, false);
    }

    public SpannableString Ra(Context context, CharSequence charSequence, int i16, int i17, Object obj, boolean z16) {
        return a0.l(context, charSequence, i16, i17, obj, z16);
    }

    public SpannableString Sa(Context context, CharSequence charSequence, int i16) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180755i = false;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180753g = false;
        h1Var.f180762p = false;
        h1Var.f180763q = false;
        h1Var.f180764r = false;
        h1Var.f180771y = 1;
        h1Var.f180756j = false;
        h1Var.f180759m = false;
        h1Var.f180757k = false;
        h1Var.f180760n = false;
        h1Var.B = true;
        return h1Var.e(charSequence, i16, true);
    }

    public SpannableString Ta(TextView textView, int i16) {
        return a0.o(textView, i16, 0, null, null, true, true);
    }

    public void aa(com.tencent.mm.pluginsdk.ui.span.x xVar) {
        a0.f180718a.add(xVar);
    }

    public SpannableString cb(TextView textView, int i16, int i17, com.tencent.mm.pluginsdk.ui.span.a aVar, int i18, Object obj) {
        LinkedList linkedList = a0.f180718a;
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
        h1Var.f180754h = a0.d();
        h1Var.f180771y = i16;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.f180761o = a0.c(i16);
        h1Var.B = true;
        h1Var.H = obj;
        h1Var.g(textView);
        h1Var.D = i17;
        h1Var.E = aVar;
        h1Var.F = i18;
        if (i16 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i16 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        return h1Var.e(textView.getText(), textSize, true);
    }

    public CharSequence da(Context context, CharSequence charSequence, Drawable drawable, boolean z16) {
        LinkedList linkedList = a0.f180718a;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence);
        int length = charSequence.length();
        int i16 = length + 1;
        spannableStringBuilder.append((CharSequence) "\u00a0");
        if (!z16) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        spannableStringBuilder.setSpan(new n(drawable, 1), length, i16, 18);
        return spannableStringBuilder;
    }

    public void fa() {
        LinkedList linkedList = a0.f180718a;
        m2.j("MicroMsg.MMSpanManager", "clear MMSpanManager cache", null);
        ((on0.f) h1.I).clear();
    }

    public x0 ga(String str, int i16, int i17, boolean z16, com.tencent.mm.pluginsdk.ui.span.u uVar) {
        return new c0(str, i16, i17, z16, uVar);
    }

    public SpannableString hb(Context context, CharSequence charSequence, int i16, boolean z16, int i17, Object obj) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180762p = true;
        h1Var.f180751e = true;
        h1Var.f180764r = true;
        h1Var.f180771y = i17;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.g(null);
        if (i17 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i17 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        if (obj != null) {
            h1Var.H = obj;
        }
        return h1Var.e(charSequence, i16, z16);
    }

    public SpannableString lb(Context context, CharSequence charSequence, int i16, int i17, Object obj, String str) {
        return a0.u(context, charSequence, i16, i17, obj, str, true);
    }

    public void ma(com.tencent.mm.pluginsdk.ui.span.x xVar) {
        a0.f180718a.remove(xVar);
    }

    public SpannableString ob(TextView textView, int i16, Object obj, String str, r rVar) {
        LinkedList linkedList = a0.f180718a;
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
        h1Var.f180754h = a0.d();
        h1Var.f180771y = i16;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.g(textView);
        h1Var.H = obj;
        h1Var.C = str;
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
        return h1Var.e(textView.getText(), textSize, true);
    }

    public void sa(TextView textView, String content, List linkList, List separatorList) {
        o.g(textView, "textView");
        o.g(content, "content");
        o.g(linkList, "linkList");
        o.g(separatorList, "separatorList");
        SpannableString spannableString = new SpannableString(content);
        int i16 = 0;
        int i17 = 0;
        for (Object obj : linkList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            s sVar = (s) obj;
            spannableString.setSpan(new t(i17, sVar), sVar.f180814b, sVar.f180815c, 17);
            i17 = i18;
        }
        for (Object obj2 : separatorList) {
            int i19 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            z0 z0Var = (z0) obj2;
            spannableString.setSpan(new ForegroundColorSpan(z0Var.f180874c), z0Var.f180872a, z0Var.f180873b, 17);
            i16 = i19;
        }
        textView.setText(spannableString);
        textView.setOnTouchListener(new v(spannableString, textView));
    }

    public SpannableString sb(Context context, CharSequence charSequence, int i16, int i17) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180754h = a0.d();
        h1Var.f180771y = i17;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = false;
        h1Var.g(null);
        h1Var.H = null;
        h1Var.C = null;
        if (i17 == 1) {
            h1Var.f180757k = true;
            h1Var.f180760n = true;
        } else if (i17 == 2) {
            h1Var.f180757k = false;
            h1Var.f180760n = false;
        }
        return h1Var.e(charSequence, i16, true);
    }

    public void vb(Context context, List list, String str, List list2, TextView textView) {
        a0.v(context, list, str, list2, Boolean.TRUE, textView, false, null);
    }

    public SpannableString ya(Context context, CharSequence charSequence, int i16, int i17) {
        LinkedList linkedList = a0.f180718a;
        h1 h1Var = new h1(context);
        h1Var.f180755i = false;
        h1Var.f180751e = true;
        h1Var.f180752f = false;
        h1Var.f180754h = a0.d();
        h1Var.f180764r = false;
        h1Var.f180771y = i17;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.f180757k = false;
        h1Var.f180760n = false;
        return h1Var.e(charSequence, i16, true);
    }
}
