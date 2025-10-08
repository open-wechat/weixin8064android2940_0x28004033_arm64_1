package com.tencent.mm.plugin.newtips;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.ui.tools.kb;

/* loaded from: classes9.dex */
public class NewTipIconSwitchKeyValuePreference extends NormalIconNewTipPreference {

    /* renamed from: a2, reason: collision with root package name */
    public TextView f143531a2;

    public NewTipIconSwitchKeyValuePreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.summary);
        this.f143531a2 = textView;
        if (textView == null) {
            return;
        }
        Context context = this.f186180d;
        int iD = j.d(context, 2.0f);
        this.f143531a2.setTextColor(kb.a(context));
        this.f143531a2.setCompoundDrawablesWithIntrinsicBounds(com.tencent.mm.R.raw.status_accountunkey, 0, 0, 0);
        this.f143531a2.setCompoundDrawablePadding(iD);
    }

    public NewTipIconSwitchKeyValuePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewTipIconSwitchKeyValuePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
