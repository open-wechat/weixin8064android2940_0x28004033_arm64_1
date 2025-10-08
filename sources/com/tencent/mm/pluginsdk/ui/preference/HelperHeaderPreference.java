package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.q0;
import com.tencent.mm.ui.tools.kb;
import dq4.a0;
import dq4.b0;
import nh5.a;
import rt.z;

/* loaded from: classes7.dex */
public class HelperHeaderPreference extends Preference {
    public final b0 K;

    public HelperHeaderPreference(Context context) {
        super(context);
        this.K = new b0();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.a_4);
        TextView textView = (TextView) view.findViewById(R.id.ni2);
        TextView textView2 = (TextView) view.findViewById(R.id.kbq);
        TextView textView3 = (TextView) view.findViewById(R.id.h0h);
        TextView textView4 = (TextView) view.findViewById(R.id.dy6);
        View viewFindViewById = view.findViewById(R.id.lal);
        textView4.setText(R.string.ce_);
        b0 b0Var = this.K;
        if (imageView != null) {
            ((w) ((z) n0.c(z.class))).aa(imageView, b0Var.f215555b);
        }
        if (textView != null) {
            int i16 = b0Var.f215557d;
            Context context = this.f186180d;
            if (i16 != 0) {
                if (i16 == 1) {
                    textView.setVisibility(0);
                    a.g(null, context != null);
                    textView.setTextColor(new kb(context).f197228a[0]);
                    textView.setText(R.string.iwo);
                } else if (i16 == 2) {
                    textView.setVisibility(8);
                }
            } else {
                textView.setVisibility(0);
                textView.setTextColor(kb.a(context));
                textView.setText(R.string.iwu);
            }
        }
        if (textView2 != null) {
            textView2.setText(b0Var.f215554a);
        }
        if (textView3 != null) {
            textView3.setText(b0Var.f215556c);
        }
        super.F(view);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a0(this, viewFindViewById));
    }

    public void T(String str, String str2, String str3) {
        b0 b0Var = this.K;
        b0Var.f215555b = str;
        b0Var.f215554a = str2;
        b0Var.f215556c = str3;
        q0 q0Var = this.f186181e;
        if (q0Var == null) {
            return;
        }
        q0Var.a(this, null);
    }

    public void V(int i16) {
        this.K.f215557d = i16;
        q0 q0Var = this.f186181e;
        if (q0Var == null) {
            return;
        }
        q0Var.a(this, null);
    }

    public HelperHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = new b0();
    }

    public HelperHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = new b0();
    }
}
