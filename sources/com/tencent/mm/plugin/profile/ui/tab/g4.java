package com.tencent.mm.plugin.profile.ui.tab;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class g4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145229d;

    public g4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145229d = contactWidgetTabBizInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145229d;
        if (contactWidgetTabBizInfo.f145164y0 == null) {
            contactWidgetTabBizInfo.f145164y0 = (ViewGroup) contactWidgetTabBizInfo.f145141d.findViewById(R.id.coz);
        }
        ViewGroup viewGroup = contactWidgetTabBizInfo.f145164y0;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(15, -1);
            ViewGroup viewGroup2 = contactWidgetTabBizInfo.f145164y0;
            if (viewGroup2 == null) {
                return;
            }
            viewGroup2.setLayoutParams(layoutParams2);
        }
    }
}
