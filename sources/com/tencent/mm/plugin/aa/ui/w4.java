package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class w4 extends com.tencent.mm.wallet_core.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68650a;

    public w4(LaunchAAUI launchAAUI) {
        this.f68650a = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.e, android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        LaunchAAUI launchAAUI = this.f68650a;
        String string = launchAAUI.getString(R.string.gaw);
        if (launchAAUI.f68322i == 2) {
            string = launchAAUI.getString(R.string.gar);
        }
        accessibilityNodeInfo.setContentDescription(String.format("%s,%s,%s", string, launchAAUI.getString(R.string.gaj), launchAAUI.getString(R.string.gan)));
    }
}
