package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class u5 implements tw4.k5 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94147d;

    public u5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94147d = exdeviceRankInfoUI;
    }

    @Override // tw4.k5
    public boolean E0() {
        View childAt;
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94147d;
        int firstVisiblePosition = exdeviceRankInfoUI.f93789e.getFirstVisiblePosition();
        return firstVisiblePosition == 0 && (childAt = exdeviceRankInfoUI.f93789e.getChildAt(firstVisiblePosition)) != null && childAt.getTop() >= 0;
    }
}
