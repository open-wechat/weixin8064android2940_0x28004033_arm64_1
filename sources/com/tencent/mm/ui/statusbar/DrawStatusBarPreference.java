package com.tencent.mm.ui.statusbar;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r;
import s35.h;

/* loaded from: classes9.dex */
public class DrawStatusBarPreference extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public h f196645e = null;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        super.initSwipeBack();
        if (getSwipeBackLayout() == null || getSwipeBackLayout().getChildCount() <= 0) {
            return;
        }
        View childAt = getSwipeBackLayout().getChildAt(0);
        getSwipeBackLayout().removeView(childAt);
        h hVar = new h(this);
        this.f196645e = hVar;
        hVar.addView(childAt, new FrameLayout.LayoutParams(-1, -1));
        getSwipeBackLayout().addView(this.f196645e);
        getSwipeBackLayout().setContentView(this.f196645e);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        return false;
    }
}
