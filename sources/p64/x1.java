package p64;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f325480a;

    /* renamed from: b, reason: collision with root package name */
    public final List f325481b;

    /* renamed from: c, reason: collision with root package name */
    public int f325482c;

    /* renamed from: d, reason: collision with root package name */
    public int f325483d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f325484e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f325485f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence f325486g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f325487h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f325488i;

    /* renamed from: j, reason: collision with root package name */
    public View.OnClickListener f325489j;

    /* renamed from: k, reason: collision with root package name */
    public g1 f325490k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f325491l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f325492m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f325493n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f325494o;

    /* renamed from: p, reason: collision with root package name */
    public int f325495p;

    /* renamed from: q, reason: collision with root package name */
    public final Transition f325496q;

    /* renamed from: r, reason: collision with root package name */
    public final n5.d1 f325497r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f325498s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f325499t;

    /* renamed from: u, reason: collision with root package name */
    public MovementMethod f325500u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f325501v;

    /* renamed from: w, reason: collision with root package name */
    public final di5.q f325502w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f325503x;

    public x1(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "textView");
        this.f325480a = textView;
        this.f325481b = new LinkedList();
        CharSequence text = textView.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        this.f325485f = text;
        this.f325486g = a3.f181964e.getString(R.string.jvn);
        this.f325487h = a3.f181964e.getString(R.string.jvp);
        this.f325488i = Integer.valueOf(R.color.BW_100_Alpha_0_6);
        this.f325494o = true;
        this.f325495p = 3;
        this.f325496q = new AutoTransition();
        this.f325497r = new w1(this);
        ViewParent parent = textView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f325498s = (ViewGroup) parent;
        this.f325500u = LinkMovementMethod.getInstance();
        this.f325502w = new v1(this);
        this.f325503x = oh5.h.a(t1.f325445d);
        if (textView.getLayoutParams().width == -2) {
            throw new RuntimeException("textView's width can't be wrap_content. Only support match_parent or specified size");
        }
    }

    public static final int b(Map map, kotlin.jvm.internal.f0 f0Var, CharSequence charSequence, CharSequence charSequence2, TextView textView, di5.q qVar, x1 x1Var, int i16, int i17) {
        CharSequence charSequence3;
        int i18 = (i16 << 16) | i17;
        Integer num = (Integer) map.get(Integer.valueOf(i18));
        if (num != null) {
            StringBuilder sb6 = new StringBuilder("verify: ");
            sb6.append(i17);
            sb6.append(" cached");
            return num.intValue();
        }
        f0Var.f292775d++;
        String str = charSequence.subSequence(i16, i17).toString() + ((Object) charSequence2);
        Context context = a3.f181960a;
        if (qVar == null || (charSequence3 = (CharSequence) qVar.invoke(str, charSequence2, Integer.valueOf(i17))) == null) {
            charSequence3 = str;
        }
        textView.setText(z05.d.a(context, charSequence3));
        int lineCount = textView.getLineCount();
        if (i17 == charSequence.length() && !kotlin.jvm.internal.o.b(str, charSequence2)) {
            x1Var.f325483d = lineCount;
            x1Var.f325484e = true;
            g1 g1Var = x1Var.f325490k;
            if (g1Var != null) {
                g1Var.onChange(lineCount);
            }
        }
        StringBuilder sb7 = new StringBuilder("verify: end:");
        sb7.append(i17);
        sb7.append(", lineCount = ");
        sb7.append(lineCount);
        sb7.append(" content:");
        sb7.append(str);
        map.put(Integer.valueOf(i18), Integer.valueOf(lineCount));
        return lineCount;
    }

    public static final void e(x1 x1Var, Transition transition) {
        x1Var.f325480a.setMaxLines(x1Var.f325495p);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextView textView = x1Var.f325480a;
        textView.setEllipsize(truncateAt);
        CharSequence text = textView.getText();
        textView.setText(z05.d.a(a3.f181960a, x1Var.f325485f));
        if (transition != null) {
            Layout layout = textView.getLayout();
            if (layout != null) {
                int height = layout.getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
                textView.setText(z05.d.a(a3.f181960a, text));
                textView.setMaxLines(Integer.MAX_VALUE);
                textView.getLayoutParams().height = height;
                textView.setLayoutParams(textView.getLayoutParams());
                p1 p1Var = new p1(x1Var, textView);
                transition.a(p1Var);
                ((LinkedList) x1Var.f325481b).add(p1Var);
            }
            n5.g1.a(x1Var.f325498s, transition);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v0, types: [di5.q] */
    public static final void h(di5.l lVar, CharSequence charSequence, TextView textView, CharSequence charSequence2, CharSequence charSequence3, di5.q qVar, di5.l lVar2, int i16) {
        CharSequence charSequenceA;
        ?? r36;
        if (i16 < 0) {
            kotlin.jvm.internal.o.d(charSequence);
            lVar.invoke(charSequence);
            return;
        }
        if (i16 >= charSequence2.length()) {
            charSequenceA = z05.d.a(a3.f181960a, charSequence2);
        } else {
            String str = charSequence2.subSequence(0, i16).toString() + ((Object) charSequence3);
            Context context = a3.f181960a;
            if (qVar != 0 && (r36 = (CharSequence) qVar.invoke(str, charSequence3, Integer.valueOf(i16))) != 0) {
                str = r36;
            }
            charSequenceA = z05.d.a(context, str);
        }
        textView.setText(charSequenceA);
        CharSequence text = textView.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        lVar2.invoke(text);
    }

    public final int a(TextView textView, CharSequence charSequence, CharSequence charSequence2, int i16, di5.q qVar) {
        int i17;
        LinkedHashMap linkedHashMap;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (textView.getLayout() == null) {
            return -1;
        }
        int iB = b(linkedHashMap2, f0Var, charSequence, charSequence2, textView, qVar, this, 0, charSequence.length());
        if (iB <= i16) {
            StringBuilder sb6 = new StringBuilder("verify <= targetLineCount, verify = ");
            sb6.append(iB);
            sb6.append(", targetLineCount = ");
            sb6.append(i16);
            textView.setText(z05.d.a(a3.f181960a, charSequence));
            return charSequence.length();
        }
        int length = charSequence.length();
        new StringBuilder("left = 0, right = ").append(length);
        int i18 = length;
        int i19 = 0;
        while (true) {
            if (i19 > i18) {
                break;
            }
            int i26 = (i19 + i18) / 2;
            int i27 = i19;
            int i28 = i18;
            int iB2 = b(linkedHashMap2, f0Var, charSequence, charSequence2, textView, qVar, this, 0, i26);
            String str = "binarySearch: (" + i27 + ", " + i26 + ", " + i28 + "), pLineCount = " + iB2;
            if (iB2 < i16) {
                str = str + ", targetLineCount = " + i16 + ", pLineCount < targetLineCount";
                i19 = i26 + 1;
                i17 = i26;
                linkedHashMap = linkedHashMap2;
            } else if (iB2 == i16) {
                int i29 = i26 + 1;
                linkedHashMap = linkedHashMap2;
                int iB3 = b(linkedHashMap2, f0Var, charSequence, charSequence2, textView, qVar, this, 0, i29);
                str = str + ", nLineCount = " + iB3;
                int i36 = i16 + 1;
                if (iB3 < i36) {
                    i17 = i26;
                    i19 = i29;
                } else if (iB3 == i36) {
                    StringBuilder sb7 = new StringBuilder("success = ");
                    sb7.append(i26);
                    sb7.append(", verifyCount = ");
                    sb7.append(f0Var.f292775d);
                    return i26;
                }
            } else {
                i17 = i26;
                linkedHashMap = linkedHashMap2;
                i28 = i17 - 1;
                i19 = i27;
            }
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            sb8.append(", text = ");
            sb8.append(charSequence.subSequence(0, i17).toString());
            sb8.append((Object) charSequence2);
            i18 = i28;
            linkedHashMap2 = linkedHashMap;
        }
        new StringBuilder("failed, verifyCount = ").append(f0Var.f292775d);
        return -1;
    }

    public final void c(boolean z16) {
        CharSequence charSequence;
        StringBuilder sb6 = new StringBuilder("collapse: isAnimationRunning:");
        sb6.append(this.f325501v);
        sb6.append(" textview:");
        TextView textview = this.f325480a;
        sb6.append(textview);
        m2.j("TextViewSuffixWrapper", sb6.toString(), null);
        if (this.f325501v) {
            return;
        }
        textview.scrollTo(0, 0);
        Transition transition = z16 ? this.f325496q : null;
        this.f325493n = true;
        CharSequence charSequence2 = this.f325486g;
        if (charSequence2 == null) {
            e(this, transition);
            return;
        }
        if (!this.f325494o || (charSequence = this.f325491l) == null) {
            CharSequence mainContent = this.f325485f;
            int i16 = this.f325495p;
            ViewGroup sceneRoot = this.f325498s;
            n1 n1Var = new n1(this);
            o1 o1Var = new o1(this, transition);
            di5.q qVar = this.f325502w;
            kotlin.jvm.internal.o.g(textview, "textview");
            kotlin.jvm.internal.o.g(mainContent, "mainContent");
            kotlin.jvm.internal.o.g(sceneRoot, "sceneRoot");
            k1 k1Var = new k1(transition, n1Var, textview, textview.getText(), this, sceneRoot);
            l1 l1Var = new l1(textview, mainContent, i16, o1Var);
            CharSequence text = textview.getText();
            if (textview.getLayout() == null) {
                textview.addOnLayoutChangeListener(new s1(textview, l1Var, this, mainContent, charSequence2, i16, qVar, text, k1Var));
                textview.requestLayout();
                return;
            } else {
                System.currentTimeMillis();
                h(l1Var, text, textview, mainContent, charSequence2, qVar, k1Var, a(this.f325480a, mainContent, charSequence2, i16, qVar));
                System.currentTimeMillis();
                return;
            }
        }
        if (kotlin.jvm.internal.o.b(charSequence, this.f325485f)) {
            return;
        }
        if (transition == null) {
            textview.setMaxLines(this.f325495p);
            textview.setEllipsize(TextUtils.TruncateAt.END);
            textview.setText(z05.d.a(a3.f181960a, this.f325491l));
            return;
        }
        CharSequence charSequence3 = this.f325491l;
        kotlin.jvm.internal.o.d(charSequence3);
        ViewGroup sceneRoot2 = this.f325498s;
        kotlin.jvm.internal.o.g(textview, "textview");
        kotlin.jvm.internal.o.g(sceneRoot2, "sceneRoot");
        CharSequence text2 = textview.getText();
        textview.setText(z05.d.a(a3.f181960a, charSequence3));
        Layout layout = textview.getLayout();
        if (layout != null) {
            int height = layout.getHeight() + textview.getPaddingTop() + textview.getPaddingBottom();
            textview.setText(z05.d.a(a3.f181960a, text2));
            textview.getLayoutParams().height = height;
            textview.setLayoutParams(textview.getLayoutParams());
            q1 q1Var = new q1(this, textview, charSequence3);
            transition.a(q1Var);
            ((LinkedList) this.f325481b).add(q1Var);
        }
        n5.g1.a(sceneRoot2, transition);
    }

    public final CharSequence d() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) this.f325485f);
        sb6.append((Object) this.f325487h);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb6.toString());
        m1 m1Var = new m1(this);
        int length = spannableStringBuilder.length();
        CharSequence charSequence = this.f325487h;
        kotlin.jvm.internal.o.d(charSequence);
        spannableStringBuilder.setSpan(m1Var, length - charSequence.length(), spannableStringBuilder.length(), 33);
        this.f325492m = spannableStringBuilder;
        return spannableStringBuilder;
    }

    public final void f(n5.b1 b1Var) {
        Transition transition = this.f325496q;
        if (transition != null) {
            transition.D(b1Var);
        }
        ((LinkedList) this.f325481b).remove(b1Var);
    }

    public final void g(CharSequence value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f325491l = null;
        this.f325492m = null;
        this.f325483d = 0;
        this.f325484e = false;
        this.f325485f = value;
        c(false);
        if (this.f325487h != null && this.f325488i != null) {
            d();
        }
        boolean z16 = value.length() == 0;
        TextView textView = this.f325480a;
        if (z16) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    public final void i(int i16, int i17, int i18, View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        TextView textView = this.f325480a;
        Resources resources = textView.getResources();
        Resources.Theme theme = textView.getContext().getTheme();
        ThreadLocal threadLocal = w3.q.f388726a;
        ((List) ((oh5.n) this.f325503x).getValue()).add(new i1(i16, i17, Integer.valueOf(w3.m.a(resources, i18, theme)), listener));
    }
}
