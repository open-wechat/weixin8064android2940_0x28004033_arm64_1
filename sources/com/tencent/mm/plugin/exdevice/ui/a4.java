package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes7.dex */
public class a4 implements tw4.j5 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f93855d;

    public a4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93855d = exdeviceProfileUI;
    }

    @Override // tw4.j5
    public boolean x5() {
        ExdeviceProfileUI exdeviceProfileUI = this.f93855d;
        ListView listView = exdeviceProfileUI.f93769q;
        View childAt = listView.getChildAt(listView.getChildCount() - 1);
        int count = exdeviceProfileUI.f93769q.getAdapter().getCount();
        return count > 0 && childAt != null && childAt.getBottom() <= exdeviceProfileUI.f93769q.getHeight() && exdeviceProfileUI.f93769q.getLastVisiblePosition() >= count - 1;
    }
}
