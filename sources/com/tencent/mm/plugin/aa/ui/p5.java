package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class p5 extends com.tencent.mm.wallet_core.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68558a;

    public p5(LaunchAAUI launchAAUI) {
        this.f68558a = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.e, android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        LaunchAAUI launchAAUI = this.f68558a;
        String string = launchAAUI.f68332r.getText().toString();
        String string2 = launchAAUI.f68334s.getText().toString();
        String string3 = launchAAUI.f68336t.getText().toString();
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setContentDescription(string + "," + string3 + string2);
        view.setImportantForAccessibility(launchAAUI.f68322i == 2 || launchAAUI.f68324m != 4 ? 1 : 2);
    }
}
