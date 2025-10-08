package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class LanguagePreference extends Preference {
    public t2 K;

    public LanguagePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.hsx);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.nh8);
        if ((weImageView != null) & (textView != null)) {
            textView.setText(this.K.f69827a);
            weImageView.setVisibility(this.K.f69830d ? 0 : 8);
            TextView textView2 = (TextView) view.findViewById(R.id.qqs);
            if (textView2 != null) {
                String str = this.K.f69828b;
                if (TextUtils.isEmpty(str)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(str);
                }
            }
        }
        M(8);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzn, viewGroup2);
        return viewG;
    }

    public void T(t2 t2Var) {
        if (t2Var != null) {
            String str = t2Var.f69829c;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.K = t2Var;
                J(str);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LanguagePreference", "setInfo info error", null);
    }

    public LanguagePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }
}
