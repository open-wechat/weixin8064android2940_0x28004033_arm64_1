package ot1;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes10.dex */
public class h extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final /* synthetic */ j f322271a;

    public h(j jVar, k kVar) {
        this.f322271a = jVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setContentDescription(this.f322271a.f322275c.getText());
    }
}
