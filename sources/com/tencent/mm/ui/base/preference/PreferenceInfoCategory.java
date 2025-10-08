package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public class PreferenceInfoCategory extends Preference {
    public PreferenceInfoCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.title);
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f186184h;
        if (charSequence == null || charSequence.length() <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(this.f186184h);
            textView.setOnClickListener(null);
        }
        ((ImageView) view.findViewById(com.tencent.mm.R.id.f39442lp)).setOnClickListener(null);
    }

    public PreferenceInfoCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = com.tencent.mm.R.layout.c0j;
    }
}
