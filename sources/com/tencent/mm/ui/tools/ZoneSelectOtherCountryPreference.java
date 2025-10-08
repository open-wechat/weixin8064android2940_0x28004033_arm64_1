package com.tencent.mm.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class ZoneSelectOtherCountryPreference extends Preference {
    public String K;
    public bc L;

    public ZoneSelectOtherCountryPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.pte);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.K)) {
            textView.setText(this.K);
        }
        view.setOnClickListener(new ac(this));
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.c01, viewGroup2);
        return viewG;
    }

    public ZoneSelectOtherCountryPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }
}
