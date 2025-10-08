package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.tools.kb;

/* loaded from: classes7.dex */
public class SwitchKeyValuePreference extends Preference {
    public TextView K;
    public boolean L;

    public SwitchKeyValuePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.summary);
        this.K = textView;
        if (textView == null) {
            return;
        }
        boolean z16 = this.L;
        Context context = this.f186180d;
        if (!z16) {
            textView.setTextColor(kb.a(context));
        } else {
            nh5.a.g(null, context != null);
            textView.setTextColor(new kb(context).f197228a[0]);
        }
    }

    public SwitchKeyValuePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = true;
        this.G = com.tencent.mm.R.layout.byv;
    }
}
