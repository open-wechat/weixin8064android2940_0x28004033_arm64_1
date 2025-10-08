package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68594d;

    public t3(LaunchAAUI launchAAUI) {
        this.f68594d = launchAAUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LaunchAAUI launchAAUI = this.f68594d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) launchAAUI.f68340v.getLayoutParams();
        View viewFindViewById = launchAAUI.findViewById(R.id.hty);
        layoutParams.leftMargin = viewFindViewById.getLeft() - 12;
        layoutParams.width = viewFindViewById.getWidth() + 24;
        layoutParams.topMargin = viewFindViewById.getTop() - 12;
        layoutParams.height = viewFindViewById.getHeight() + 24;
        launchAAUI.f68340v.setLayoutParams(layoutParams);
    }
}
