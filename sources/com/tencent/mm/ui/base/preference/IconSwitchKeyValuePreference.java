package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.tools.kb;

/* loaded from: classes9.dex */
public class IconSwitchKeyValuePreference extends IconPreference {
    public TextView Q1;
    public int R1;

    public IconSwitchKeyValuePreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        this.Q1 = (TextView) view.findViewById(R.id.summary);
        m0();
    }

    public final void m0() {
        if (this.Q1 == null) {
            return;
        }
        Context context = this.f186180d;
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 2.0f);
        this.Q1.setTextColor(kb.a(context));
        int i16 = this.R1;
        if (i16 == 0) {
            this.Q1.setCompoundDrawablesWithIntrinsicBounds(com.tencent.mm.R.raw.status_accountunkey, 0, 0, 0);
            this.Q1.setCompoundDrawablePadding(iD);
        } else if (i16 == 1) {
            this.Q1.setCompoundDrawablesWithIntrinsicBounds(com.tencent.mm.R.raw.status_accountkey, 0, 0, 0);
            this.Q1.setCompoundDrawablePadding(iD);
        } else if (i16 != 2) {
            this.Q1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.Q1.setCompoundDrawablesWithIntrinsicBounds(com.tencent.mm.R.raw.status_accountkey_off, 0, 0, 0);
            this.Q1.setCompoundDrawablePadding(iD);
        }
    }

    public IconSwitchKeyValuePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconSwitchKeyValuePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.R1 = 0;
    }
}
