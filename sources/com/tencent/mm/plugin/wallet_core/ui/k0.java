package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class k0 extends Preference {
    public View K;
    public String L;
    public int M;
    public boolean N;
    public final int P;
    public final int Q;
    public View.OnClickListener R;
    public View S;

    public k0(Context context) {
        super(context, null);
        this.K = null;
        this.M = Integer.MAX_VALUE;
        this.P = -1;
        this.Q = -1;
        this.G = R.layout.bmr;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        int i16;
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.hq_);
        TextView textView2 = (TextView) view.findViewById(R.id.owm);
        textView.setText(this.f186184h);
        this.S = view;
        int i17 = this.M;
        if (i17 != Integer.MAX_VALUE) {
            textView2.setTextColor(i17);
        }
        boolean z16 = this.N;
        Context context = this.f186180d;
        if (!z16) {
            textView2.setOnClickListener(null);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = this.L;
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
            return;
        }
        int i18 = this.P;
        if (i18 >= 0 && (i16 = this.Q) > 0) {
            b4 b4Var = new b4(context);
            SpannableString spannableString = new SpannableString(this.L);
            b4Var.f170114d = new j0(this);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            spannableString.setSpan(b4Var, i18, i16, 33);
            textView2.setText(spannableString);
            return;
        }
        int i19 = this.M;
        if (i19 != Integer.MAX_VALUE) {
            textView2.setTextColor(i19);
        } else {
            textView2.setTextColor(context.getResources().getColor(R.color.f36205xs));
        }
        textView2.setOnClickListener(this.R);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        String str2 = this.L;
        float textSize2 = textView2.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize2));
    }
}
