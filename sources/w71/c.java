package w71;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class c extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f389491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f389492b;

    public c(String str, String str2) {
        this.f389491a = str;
        this.f389492b = str2;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        String str = this.f389491a;
        if (!x8.K0(str)) {
            accessibilityNodeInfo.setContentDescription(str);
        }
        String str2 = this.f389492b;
        if (x8.K0(str2) || !str2.equalsIgnoreCase("button")) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.setClassName(TextView.class.getName());
        } else {
            accessibilityNodeInfo.setClickable(true);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    }
}
