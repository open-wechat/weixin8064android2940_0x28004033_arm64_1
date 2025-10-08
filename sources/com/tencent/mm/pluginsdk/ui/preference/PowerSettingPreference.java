package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class PowerSettingPreference extends Preference {
    public View K;

    public PowerSettingPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.K == null) {
            View viewG = super.G(viewGroup);
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            viewGroup2.addView(LayoutInflater.from(this.f186180d).inflate(R.layout.cb6, (ViewGroup) null), new AbsListView.LayoutParams(-1, -2));
            this.K = viewG;
        }
        return this.K;
    }

    public PowerSettingPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
