package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p8 extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final /* synthetic */ SelectRemittanceContactUI f148586a;

    public p8(SelectRemittanceContactUI selectRemittanceContactUI) {
        this.f148586a = selectRemittanceContactUI;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setContentDescription(this.f148586a.getString(R.string.kz8));
    }
}
