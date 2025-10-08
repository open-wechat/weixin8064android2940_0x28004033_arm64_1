package ot1;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class i extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final /* synthetic */ j f322272a;

    public i(j jVar, k kVar) {
        this.f322272a = jVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setContentDescription(this.f322272a.f322276d.f322278e.getString(R.string.nct));
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }
}
