package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class PreferenceFooterCategory extends Preference {
    public TextView K;
    public boolean L;

    public PreferenceFooterCategory(Context context) {
        super(context);
        this.L = false;
        this.G = R.layout.c0g;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        this.K = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f186184h;
        if (charSequence == null || charSequence.length() <= 0) {
            this.K.setVisibility(8);
            return;
        }
        this.K.setVisibility(0);
        this.K.setText(this.f186184h);
        if (this.L) {
            this.K.setTextSize(0, 38.0f);
            return;
        }
        this.K.setTextSize(0, is4.a.f(r2, R.dimen.f36443b3) * is4.a.m(this.f186180d));
    }

    public PreferenceFooterCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = false;
        this.G = R.layout.c0g;
    }

    public PreferenceFooterCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = false;
        this.G = R.layout.c0g;
    }
}
