package com.tencent.mm.pluginsdk.ui.applet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import xp4.b2;

/* loaded from: classes4.dex */
public class ContactListCustomPreference extends Preference {
    public int K;
    public final View.OnTouchListener L;

    public ContactListCustomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = -1;
        this.L = new b2(this);
        this.G = R.layout.bz6;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        int i16 = this.K;
        if (i16 >= 0) {
            view.setBackgroundResource(i16);
        }
    }

    public ContactListCustomPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = -1;
        this.L = new b2(this);
        this.G = R.layout.bz6;
    }
}
