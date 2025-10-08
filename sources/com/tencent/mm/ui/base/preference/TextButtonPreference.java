package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.ui.ad;

/* loaded from: classes.dex */
public class TextButtonPreference extends Preference {
    public TextButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.title);
        if (textView != null) {
            textView.setText(this.f186184h);
            textView.setEnabled(D());
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        super.G(viewGroup);
        return ad.b(this.f186180d).inflate(com.tencent.mm.R.layout.byy, viewGroup, false);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public int u() {
        return com.tencent.mm.R.layout.byy;
    }

    public TextButtonPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
