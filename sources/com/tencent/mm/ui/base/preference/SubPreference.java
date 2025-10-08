package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class SubPreference extends Preference {
    public View K;

    public SubPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        View viewFindViewById = view.findViewById(R.id.m7k);
        this.K = viewFindViewById;
        if (this.f186182f != null) {
            viewFindViewById.setOnClickListener(new s0(this));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.c1h, viewGroup2);
        return viewG;
    }

    public SubPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SubPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
