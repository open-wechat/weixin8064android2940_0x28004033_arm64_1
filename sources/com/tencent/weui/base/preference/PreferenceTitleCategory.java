package com.tencent.weui.base.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public class PreferenceTitleCategory extends PreferenceCategory {
    public PreferenceTitleCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        TextView textView = (TextView) view.findViewById(R.id.title);
        if (textView == null) {
            return;
        }
        if (getTitle() == null || getTitle().length() <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(getTitle());
        }
    }

    public PreferenceTitleCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        if (getLayoutResource() != com.tencent.mm.R.layout.c0i) {
            setLayoutResource(com.tencent.mm.R.layout.c0e);
        }
    }
}
