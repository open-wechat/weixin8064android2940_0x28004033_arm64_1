package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final /* synthetic */ class SnsSettingUI$$g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f157586d;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SnsSettingUI.h;
        SnsSettingUI snsSettingUI = this.f157586d;
        snsSettingUI.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$onCreate$6", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        snsSettingUI.finish();
        SnsMethodCalculate.markEndTimeMs("lambda$onCreate$6", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        return false;
    }
}
