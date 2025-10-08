package m4;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import g4.o1;
import g4.y0;
import h4.f;
import h4.l;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b extends g4.c {

    /* renamed from: e */
    public final /* synthetic */ DrawerLayout f302202e;

    public b(DrawerLayout drawerLayout) {
        this.f302202e = drawerLayout;
        new Rect();
    }

    @Override // g4.c
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        accessibilityEvent.getText();
        DrawerLayout drawerLayout = this.f302202e;
        View viewF = drawerLayout.f();
        if (viewF == null) {
            return true;
        }
        int iH = drawerLayout.h(viewF);
        drawerLayout.getClass();
        WeakHashMap weakHashMap = o1.f235921a;
        Gravity.getAbsoluteGravity(iH, y0.d(drawerLayout));
        return true;
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(DrawerLayout.class.getName());
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        int[] iArr = DrawerLayout.G;
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.n(DrawerLayout.class.getName());
        lVar.r(false);
        AccessibilityNodeInfo accessibilityNodeInfo = lVar.f258879a;
        accessibilityNodeInfo.setFocused(false);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f.f258860e.f258873a);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f.f258861f.f258873a);
    }

    @Override // g4.c
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        int[] iArr = DrawerLayout.G;
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}
