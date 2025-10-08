package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes7.dex */
public class b4 implements tw4.k5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceProfileUI f93865d;

    public b4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93865d = exdeviceProfileUI;
    }

    @Override // tw4.k5
    public boolean E0() {
        ExdeviceProfileUI exdeviceProfileUI = this.f93865d;
        if (exdeviceProfileUI.f93769q.getFirstVisiblePosition() != 0) {
            return false;
        }
        ListView listView = exdeviceProfileUI.f93769q;
        View childAt = listView.getChildAt(listView.getFirstVisiblePosition());
        return childAt != null && childAt.getTop() >= 0;
    }
}
