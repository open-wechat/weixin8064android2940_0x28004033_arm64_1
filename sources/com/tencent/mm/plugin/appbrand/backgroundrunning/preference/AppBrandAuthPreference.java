package com.tencent.mm.plugin.appbrand.backgroundrunning.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class AppBrandAuthPreference extends Preference {
    public boolean K;
    public String L;
    public TextView M;
    public CheckBox N;

    public AppBrandAuthPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.btf);
        this.N = checkBox;
        if (checkBox != null) {
            checkBox.setChecked(this.K);
        }
        TextView textView = (TextView) view.findViewById(R.id.a7v);
        this.M = textView;
        if (textView != null && !x8.K0(this.L)) {
            this.M.setText(this.L);
        }
        M(8);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        ((LayoutInflater) this.f186180d.getSystemService("layout_inflater")).inflate(R.layout.f44165fz, viewGroup2);
        return viewG;
    }

    public void T(boolean z16) {
        this.K = z16;
        CheckBox checkBox = this.N;
        if (checkBox != null) {
            checkBox.setChecked(z16);
        }
    }

    public AppBrandAuthPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = false;
        this.G = R.layout.byv;
    }
}
