package g4;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.tencent.mm.R;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public class c {
    private static final View.AccessibilityDelegate DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    public c() {
        this(DEFAULT_DELEGATE);
    }

    public static List<h4.f> getActionList(View view) {
        List<h4.f> list = (List) view.getTag(R.id.nwf);
        return list == null ? Collections.emptyList() : list;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public h4.p getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderA = b.a(this.mOriginalDelegate, view);
        if (accessibilityNodeProviderA != null) {
            return new h4.p(accessibilityNodeProviderA);
        }
        return null;
    }

    public View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, lVar.f258879a);
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean performAccessibilityAction(android.view.View r7, int r8, android.os.Bundle r9) {
        /*
            r6 = this;
            java.util.List r0 = getActionList(r7)
            r1 = 0
            r2 = r1
        L6:
            int r3 = r0.size()
            r4 = 0
            if (r2 >= r3) goto L3e
            java.lang.Object r3 = r0.get(r2)
            h4.f r3 = (h4.f) r3
            java.lang.Object r5 = r3.f258873a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r5 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r5
            int r5 = r5.getId()
            if (r5 != r8) goto L3b
            h4.a0 r0 = r3.f258876d
            if (r0 == 0) goto L3e
            java.lang.Class r2 = r3.f258875c
            if (r2 != 0) goto L26
            goto L36
        L26:
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L36
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.Exception -> L36
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L36
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L36
            s.e.a(r2)     // Catch: java.lang.Exception -> L36
            throw r4     // Catch: java.lang.Exception -> L36
        L36:
            boolean r0 = r0.a(r7, r4)
            goto L3f
        L3b:
            int r2 = r2 + 1
            goto L6
        L3e:
            r0 = r1
        L3f:
            if (r0 != 0) goto L47
            android.view.View$AccessibilityDelegate r0 = r6.mOriginalDelegate
            boolean r0 = g4.b.b(r0, r7, r8, r9)
        L47:
            if (r0 != 0) goto Laa
            r2 = 2131296367(0x7f09006f, float:1.8210649E38)
            if (r8 != r2) goto Laa
            if (r9 == 0) goto Laa
            java.lang.String r8 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r0 = -1
            int r8 = r9.getInt(r8, r0)
            r9 = 2131320699(0x7f095f7b, float:1.826E38)
            java.lang.Object r9 = r7.getTag(r9)
            android.util.SparseArray r9 = (android.util.SparseArray) r9
            if (r9 == 0) goto La9
            java.lang.Object r8 = r9.get(r8)
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8
            if (r8 == 0) goto La9
            java.lang.Object r8 = r8.get()
            android.text.style.ClickableSpan r8 = (android.text.style.ClickableSpan) r8
            r9 = 1
            if (r8 == 0) goto La2
            android.view.accessibility.AccessibilityNodeInfo r0 = r7.createAccessibilityNodeInfo()
            java.lang.CharSequence r0 = r0.getText()
            boolean r2 = r0 instanceof android.text.Spanned
            if (r2 == 0) goto L8f
            r2 = r0
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r0 = r0.length()
            java.lang.Class<android.text.style.ClickableSpan> r3 = android.text.style.ClickableSpan.class
            java.lang.Object[] r0 = r2.getSpans(r1, r0, r3)
            r4 = r0
            android.text.style.ClickableSpan[] r4 = (android.text.style.ClickableSpan[]) r4
        L8f:
            r0 = r1
        L90:
            if (r4 == 0) goto La2
            int r2 = r4.length
            if (r0 >= r2) goto La2
            r2 = r4[r0]
            boolean r2 = r8.equals(r2)
            if (r2 == 0) goto L9f
            r0 = r9
            goto La3
        L9f:
            int r0 = r0 + 1
            goto L90
        La2:
            r0 = r1
        La3:
            if (r0 == 0) goto La9
            r8.onClick(r7)
            r1 = r9
        La9:
            r0 = r1
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.c.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
    }

    public void sendAccessibilityEvent(View view, int i16) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, i16);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public c(View.AccessibilityDelegate accessibilityDelegate) {
        this.mOriginalDelegate = accessibilityDelegate;
        this.mBridge = new a(this);
    }
}
