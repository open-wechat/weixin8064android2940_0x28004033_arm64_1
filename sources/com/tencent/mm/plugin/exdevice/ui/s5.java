package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes7.dex */
public class s5 implements tw4.j5 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94115d;

    public s5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94115d = exdeviceRankInfoUI;
    }

    @Override // tw4.j5
    public boolean x5() {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94115d;
        ListView listView = exdeviceRankInfoUI.f93789e;
        View childAt = listView.getChildAt(listView.getChildCount() - 1);
        int count = exdeviceRankInfoUI.f93789e.getCount();
        return count > 0 && childAt != null && childAt.getBottom() <= exdeviceRankInfoUI.f93789e.getHeight() && exdeviceRankInfoUI.f93789e.getLastVisiblePosition() == count - 1;
    }
}
