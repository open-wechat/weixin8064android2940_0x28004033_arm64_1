package o9;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import h4.l;

/* loaded from: classes12.dex */
public class f extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f317357e;

    public f(i iVar) {
        this.f317357e = iVar;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        boolean z16 = this.f317357e.f317360g;
        AccessibilityNodeInfo accessibilityNodeInfo = lVar.f258879a;
        if (!z16) {
            accessibilityNodeInfo.setDismissable(false);
        } else {
            lVar.a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        }
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        if (i16 == 1048576) {
            i iVar = this.f317357e;
            if (iVar.f317360g) {
                iVar.cancel();
                return true;
            }
        }
        return super.performAccessibilityAction(view, i16, bundle);
    }
}
