package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.tools.kb;
import nh5.a;
import rt.z;
import yf3.n7;

@Deprecated
/* loaded from: classes7.dex */
public class HelperHeaderPreference extends Preference {
    public TextView K;
    public ImageView L;
    public TextView M;
    public TextView N;
    public d3 P;
    public n7 Q;
    public boolean R;

    public HelperHeaderPreference(Context context) {
        super(context);
        this.R = false;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.L = (ImageView) view.findViewById(R.id.cav);
        this.M = (TextView) view.findViewById(R.id.cdv);
        this.K = (TextView) view.findViewById(R.id.cdf);
        this.N = (TextView) view.findViewById(R.id.f40528cd0);
        this.R = true;
        T();
        super.F(view);
    }

    public final void T() {
        d3 d3Var;
        if (!this.R || (d3Var = this.P) == null) {
            m2.s("MicroMsg.HelperHeaderPreference", "initView : bindView = " + this.R + "contact = " + this.P, null);
            return;
        }
        String strH1 = d3Var.h1();
        if (this.L != null && this.P.h1().equals(strH1)) {
            ((w) ((z) n0.c(z.class))).aa(this.L, strH1);
        }
        TextView textView = this.K;
        if (textView != null) {
            textView.setText(this.P.k2());
        }
        n7 n7Var = this.Q;
        if (n7Var != null) {
            n7Var.a(this);
            CharSequence hint = this.Q.getHint();
            if (hint == null) {
                this.N.setVisibility(8);
            } else {
                this.N.setText(hint);
                this.N.setVisibility(0);
            }
        }
    }

    public void V(d3 d3Var, n7 n7Var) {
        n7 n7Var2 = this.Q;
        if (n7Var2 != null) {
            n7Var2.onDetach();
        }
        a.g(null, d3Var != null);
        this.P = d3Var;
        this.Q = n7Var;
        T();
    }

    public void W(boolean z16) {
        if (this.Q == null) {
            return;
        }
        Context context = this.f186180d;
        if (!z16) {
            this.M.setTextColor(kb.a(context));
            this.M.setText(R.string.iwu);
            this.M.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bnh, 0, 0, 0);
        } else {
            TextView textView = this.M;
            a.g(null, context != null);
            textView.setTextColor(new kb(context).f197228a[0]);
            this.M.setText(R.string.iwo);
            this.M.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bni, 0, 0, 0);
        }
    }

    public HelperHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = false;
    }

    public HelperHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.R = false;
    }
}
