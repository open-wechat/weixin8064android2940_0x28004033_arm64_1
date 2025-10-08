package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class SummaryTextPreference extends Preference {
    public TextView K;
    public String L;

    public SummaryTextPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = null;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.K = (TextView) view.findViewById(R.id.summary);
        if (TextUtils.isEmpty(this.L)) {
            return;
        }
        try {
            this.K.setTypeface(Typeface.createFromAsset(a3.f181960a.getAssets(), this.L));
            m2.j("MicroMsg.SummaryTextPreference", "setTypeface assets: %s", this.L);
        } catch (Exception e16) {
            m2.e("MicroMsg.SummaryTextPreference", "setTypeface assets path exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public SummaryTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = null;
    }

    public SummaryTextPreference(Context context) {
        super(context);
        this.L = null;
    }
}
