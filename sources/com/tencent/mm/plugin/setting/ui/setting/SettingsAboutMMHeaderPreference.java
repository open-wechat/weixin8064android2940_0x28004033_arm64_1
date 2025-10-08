package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class SettingsAboutMMHeaderPreference extends Preference {
    public String K;

    public SettingsAboutMMHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.oxh);
        TextView textView = (TextView) view.findViewById(R.id.bj);
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.ij2));
        }
        ((TextView) view.findViewById(R.id.bi)).setText(String.format("%s %s", "Version", this.K));
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new r5(this));
        }
    }

    public SettingsAboutMMHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = "";
    }

    public SettingsAboutMMHeaderPreference(Context context) {
        super(context);
        this.K = "";
    }
}
