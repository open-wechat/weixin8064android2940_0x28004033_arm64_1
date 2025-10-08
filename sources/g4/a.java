package g4;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class a extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final c f235870a;

    public a(c cVar) {
        this.f235870a = cVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f235870a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        h4.p accessibilityNodeProvider = this.f235870a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return (AccessibilityNodeProvider) accessibilityNodeProvider.f258883a;
        }
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f235870a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Object tag;
        Object tag2;
        Object tag3;
        int iKeyAt;
        h4.l lVar = new h4.l(accessibilityNodeInfo);
        WeakHashMap weakHashMap = o1.f235921a;
        int i16 = Build.VERSION.SDK_INT;
        int i17 = 0;
        if (i16 >= 28) {
            tag = Boolean.valueOf(h1.d(view));
        } else {
            tag = view.getTag(R.id.nx5);
            if (!Boolean.class.isInstance(tag)) {
                tag = null;
            }
        }
        Boolean bool = (Boolean) tag;
        lVar.s(bool != null && bool.booleanValue());
        if (i16 >= 28) {
            tag2 = Boolean.valueOf(h1.c(view));
        } else {
            tag2 = view.getTag(R.id.nwh);
            if (!Boolean.class.isInstance(tag2)) {
                tag2 = null;
            }
        }
        Boolean bool2 = (Boolean) tag2;
        boolean z16 = bool2 != null && bool2.booleanValue();
        if (i16 >= 28) {
            accessibilityNodeInfo.setHeading(z16);
        } else {
            lVar.j(2, z16);
        }
        CharSequence charSequenceG = o1.g(view);
        if (i16 >= 28) {
            accessibilityNodeInfo.setPaneTitle(charSequenceG);
        } else {
            h4.g.c(accessibilityNodeInfo).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceG);
        }
        if (i16 >= 30) {
            tag3 = j1.b(view);
        } else {
            tag3 = view.getTag(R.id.nx6);
            if (!CharSequence.class.isInstance(tag3)) {
                tag3 = null;
            }
        }
        lVar.u((CharSequence) tag3);
        this.f235870a.onInitializeAccessibilityNodeInfo(view, lVar);
        CharSequence text = accessibilityNodeInfo.getText();
        if (i16 < 26) {
            h4.g.c(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            h4.g.c(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            h4.g.c(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            h4.g.c(accessibilityNodeInfo).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.nwg);
            if (sparseArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                    if (((WeakReference) sparseArray.valueAt(i18)).get() == null) {
                        arrayList.add(Integer.valueOf(i18));
                    }
                }
                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                    sparseArray.remove(((Integer) arrayList.get(i19)).intValue());
                }
            }
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                h4.g.c(lVar.f258879a).putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.f39090c4);
                SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.nwg);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    view.setTag(R.id.nwg, sparseArray2);
                }
                int i26 = 0;
                while (i26 < clickableSpanArr.length) {
                    ClickableSpan clickableSpan = clickableSpanArr[i26];
                    int i27 = i17;
                    while (true) {
                        if (i27 >= sparseArray2.size()) {
                            iKeyAt = h4.l.f258878d;
                            h4.l.f258878d = iKeyAt + 1;
                            break;
                        } else {
                            if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i27)).get())) {
                                iKeyAt = sparseArray2.keyAt(i27);
                                break;
                            }
                            i27++;
                        }
                    }
                    sparseArray2.put(iKeyAt, new WeakReference(clickableSpanArr[i26]));
                    ClickableSpan clickableSpan2 = clickableSpanArr[i26];
                    Spanned spanned = (Spanned) text;
                    lVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                    lVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                    lVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                    lVar.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(iKeyAt));
                    i26++;
                    i17 = 0;
                }
            }
        }
        List<h4.f> actionList = c.getActionList(view);
        for (int i28 = 0; i28 < actionList.size(); i28++) {
            lVar.b(actionList.get(i28));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f235870a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f235870a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        return this.f235870a.performAccessibilityAction(view, i16, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i16) {
        this.f235870a.sendAccessibilityEvent(view, i16);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f235870a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
