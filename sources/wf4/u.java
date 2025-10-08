package wf4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f391734a;

    /* renamed from: b, reason: collision with root package name */
    public final View f391735b;

    /* renamed from: c, reason: collision with root package name */
    public int f391736c;

    /* renamed from: d, reason: collision with root package name */
    public int f391737d;

    /* renamed from: e, reason: collision with root package name */
    public int f391738e;

    /* renamed from: f, reason: collision with root package name */
    public final int f391739f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f391740g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f391741h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f391742i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f391743j;

    /* renamed from: k, reason: collision with root package name */
    public final LinearLayout f391744k;

    /* renamed from: l, reason: collision with root package name */
    public final ViewGroup f391745l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f391746m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f391747n;

    public u(Context context, View root) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        this.f391734a = context;
        this.f391735b = root;
        this.f391736c = 1;
        this.f391740g = (LinearLayout) root.findViewById(R.id.q2o);
        this.f391741h = (LinearLayout) root.findViewById(R.id.q2g);
        this.f391742i = (TextView) root.findViewById(R.id.q2i);
        this.f391743j = (TextView) root.findViewById(R.id.q2t);
        this.f391744k = (LinearLayout) root.findViewById(R.id.q2w);
        this.f391745l = (ViewGroup) root.findViewById(R.id.q2h);
        this.f391746m = (TextView) root.findViewById(R.id.q2j);
        this.f391747n = (TextView) root.findViewById(R.id.q2u);
        this.f391739f = is4.a.B(context) - is4.a.b(context, 72);
    }

    public final void a(z1 z1Var) {
        if (z1Var != null) {
            this.f391741h.setOnClickListener(z1Var);
            this.f391745l.setOnClickListener(z1Var);
        }
    }

    public final void b(int i16, int i17, long j16, long j17) {
        String strR;
        this.f391737d = i16;
        this.f391738e = i17;
        TextView textView = this.f391747n;
        TextView textView2 = this.f391743j;
        if (j16 == 0 && j17 == 0) {
            textView2.setVisibility(8);
            textView.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView.setVisibility(0);
        }
        double d16 = 100;
        Object[] objArr = {com.tencent.mm.wallet_core.ui.r1.o(Math.abs(j17) / d16)};
        Context context = this.f391734a;
        String string = context.getString(R.string.f49289lh3, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.f49290lh4, com.tencent.mm.wallet_core.ui.r1.o(Math.abs(j16) / d16));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = string + "  " + string2;
        int i18 = this.f391736c;
        if (i18 == 1) {
            strR = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.ld_), com.tencent.mm.wallet_core.ui.r1.f(i16));
            kotlin.jvm.internal.o.d(strR);
        } else if (i18 == 2) {
            strR = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(i16));
            kotlin.jvm.internal.o.d(strR);
        } else {
            String strR2 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(i16));
            String strR3 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(i17));
            if (i16 / 10000 == i17 / 10000) {
                strR3 = com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.f47982fc2), com.tencent.mm.wallet_core.ui.r1.f(i17));
            }
            strR = strR2 + '-' + strR3;
        }
        float fMeasureText = textView2.getPaint().measureText(str);
        TextView textView3 = this.f391742i;
        float fMeasureText2 = textView3.getPaint().measureText(strR);
        int i19 = this.f391736c;
        LinearLayout linearLayout = this.f391744k;
        LinearLayout linearLayout2 = this.f391740g;
        if (i19 != 1 || fMeasureText + fMeasureText2 >= this.f391739f) {
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            textView.setText(str);
            this.f391746m.setText(strR);
            return;
        }
        linearLayout2.setVisibility(0);
        linearLayout.setVisibility(8);
        textView2.setText(str);
        textView3.setText(strR);
    }
}
