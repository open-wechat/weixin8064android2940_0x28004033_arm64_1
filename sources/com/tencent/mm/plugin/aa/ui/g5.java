package com.tencent.mm.plugin.aa.ui;

import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68472d;

    public g5(LaunchAAUI launchAAUI) {
        this.f68472d = launchAAUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LaunchAAUI launchAAUI = this.f68472d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) launchAAUI.I1.getLayoutParams();
        layoutParams.height = 0;
        launchAAUI.I1.setLayoutParams(layoutParams);
    }
}
