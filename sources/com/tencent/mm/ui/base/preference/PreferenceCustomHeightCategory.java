package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class PreferenceCustomHeightCategory extends Preference {
    public int K;

    public PreferenceCustomHeightCategory(Context context) {
        super(context);
        this.K = 0;
        this.G = R.layout.byz;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.K != 0) {
            ((TextView) view.findViewById(android.R.id.title)).setHeight(this.K);
        }
    }

    public PreferenceCustomHeightCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = 0;
        this.G = R.layout.byz;
    }

    public PreferenceCustomHeightCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = 0;
        this.G = R.layout.byz;
    }
}
