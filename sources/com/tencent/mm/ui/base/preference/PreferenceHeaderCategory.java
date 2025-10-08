package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class PreferenceHeaderCategory extends Preference {
    public PreferenceHeaderCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        viewG.findViewById(R.id.title).setBackgroundResource(com.tencent.mm.R.drawable.bfk);
        return viewG;
    }

    public PreferenceHeaderCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = com.tencent.mm.R.layout.c08;
    }
}
