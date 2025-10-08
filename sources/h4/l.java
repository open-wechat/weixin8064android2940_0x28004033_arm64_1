package h4;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public class l {

    /* renamed from: d, reason: collision with root package name */
    public static int f258878d;

    /* renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo f258879a;

    /* renamed from: b, reason: collision with root package name */
    public int f258880b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f258881c = -1;

    public l(Object obj) {
        this.f258879a = (AccessibilityNodeInfo) obj;
    }

    public static String d(int i16) {
        if (i16 == 1) {
            return "ACTION_FOCUS";
        }
        if (i16 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i16) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i16) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i16) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i16) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public void a(int i16) {
        this.f258879a.addAction(i16);
    }

    public void b(f fVar) {
        this.f258879a.addAction((AccessibilityNodeInfo.AccessibilityAction) fVar.f258873a);
    }

    public final List c(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        ArrayList<Integer> integerArrayList = g.c(accessibilityNodeInfo).getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        g.c(accessibilityNodeInfo).putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public final boolean e(int i16) {
        Bundle bundleC = g.c(this.f258879a);
        return bundleC != null && (bundleC.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i16) == i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = lVar.f258879a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.f258879a;
        if (accessibilityNodeInfo2 == null) {
            if (accessibilityNodeInfo != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            return false;
        }
        return this.f258881c == lVar.f258881c && this.f258880b == lVar.f258880b;
    }

    public void f(Rect rect) {
        this.f258879a.getBoundsInParent(rect);
    }

    public CharSequence g() {
        int i16 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        return i16 >= 30 ? h.b(accessibilityNodeInfo) : g.c(accessibilityNodeInfo).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public CharSequence h() {
        boolean z16 = !c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        if (!z16) {
            return accessibilityNodeInfo.getText();
        }
        List listC = c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listC2 = c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listC3 = c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listC4 = c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i16 = 0; i16 < listC.size(); i16++) {
            spannableString.setSpan(new a(((Integer) listC4.get(i16)).intValue(), this, g.c(accessibilityNodeInfo).getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listC.get(i16)).intValue(), ((Integer) listC2.get(i16)).intValue(), ((Integer) listC3.get(i16)).intValue());
        }
        return spannableString;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i(boolean z16) {
        this.f258879a.setAccessibilityFocused(z16);
    }

    public final void j(int i16, boolean z16) {
        Bundle bundleC = g.c(this.f258879a);
        if (bundleC != null) {
            int i17 = bundleC.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i16);
            if (!z16) {
                i16 = 0;
            }
            bundleC.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i16 | i17);
        }
    }

    public void k(Rect rect) {
        this.f258879a.setBoundsInParent(rect);
    }

    public void l(Rect rect) {
        this.f258879a.setBoundsInScreen(rect);
    }

    public void m(boolean z16) {
        this.f258879a.setCheckable(z16);
    }

    public void n(CharSequence charSequence) {
        this.f258879a.setClassName(charSequence);
    }

    public void o(Object obj) {
        this.f258879a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((k) obj).f258877a);
    }

    public void p(CharSequence charSequence) {
        this.f258879a.setContentDescription(charSequence);
    }

    public void q(boolean z16) {
        this.f258879a.setEnabled(z16);
    }

    public void r(boolean z16) {
        this.f258879a.setFocusable(z16);
    }

    public void s(boolean z16) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f258879a.setScreenReaderFocusable(z16);
        } else {
            j(1, z16);
        }
    }

    public void t(boolean z16) {
        this.f258879a.setScrollable(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public String toString() {
        ?? EmptyList;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        Rect rect = new Rect();
        f(rect);
        sb6.append("; boundsInParent: " + rect);
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        accessibilityNodeInfo.getBoundsInScreen(rect);
        sb6.append("; boundsInScreen: " + rect);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 34) {
            j.a(accessibilityNodeInfo, rect);
        } else {
            Rect rect2 = (Rect) g.c(accessibilityNodeInfo).getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if (rect2 != null) {
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
        sb6.append("; boundsInWindow: " + rect);
        sb6.append("; packageName: ");
        sb6.append(accessibilityNodeInfo.getPackageName());
        sb6.append("; className: ");
        sb6.append(accessibilityNodeInfo.getClassName());
        sb6.append("; text: ");
        sb6.append(h());
        sb6.append("; error: ");
        sb6.append(accessibilityNodeInfo.getError());
        sb6.append("; maxTextLength: ");
        sb6.append(accessibilityNodeInfo.getMaxTextLength());
        sb6.append("; stateDescription: ");
        sb6.append(g());
        sb6.append("; contentDescription: ");
        sb6.append(accessibilityNodeInfo.getContentDescription());
        sb6.append("; tooltipText: ");
        sb6.append(i16 >= 28 ? accessibilityNodeInfo.getTooltipText() : g.c(accessibilityNodeInfo).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY"));
        sb6.append("; viewIdResName: ");
        sb6.append(accessibilityNodeInfo.getViewIdResourceName());
        sb6.append("; uniqueId: ");
        sb6.append(i16 >= 33 ? i.g(accessibilityNodeInfo) : g.c(accessibilityNodeInfo).getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY"));
        sb6.append("; checkable: ");
        sb6.append(accessibilityNodeInfo.isCheckable());
        sb6.append("; checked: ");
        sb6.append(accessibilityNodeInfo.isChecked());
        sb6.append("; focusable: ");
        sb6.append(accessibilityNodeInfo.isFocusable());
        sb6.append("; focused: ");
        sb6.append(accessibilityNodeInfo.isFocused());
        sb6.append("; selected: ");
        sb6.append(accessibilityNodeInfo.isSelected());
        sb6.append("; clickable: ");
        sb6.append(accessibilityNodeInfo.isClickable());
        sb6.append("; longClickable: ");
        sb6.append(accessibilityNodeInfo.isLongClickable());
        sb6.append("; contextClickable: ");
        sb6.append(accessibilityNodeInfo.isContextClickable());
        sb6.append("; enabled: ");
        sb6.append(accessibilityNodeInfo.isEnabled());
        sb6.append("; password: ");
        sb6.append(accessibilityNodeInfo.isPassword());
        sb6.append("; scrollable: " + accessibilityNodeInfo.isScrollable());
        sb6.append("; containerTitle: ");
        sb6.append(i16 >= 34 ? j.b(accessibilityNodeInfo) : g.c(accessibilityNodeInfo).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY"));
        sb6.append("; granularScrollingSupported: ");
        sb6.append(e(67108864));
        sb6.append("; importantForAccessibility: ");
        sb6.append(accessibilityNodeInfo.isImportantForAccessibility());
        sb6.append("; visible: ");
        sb6.append(accessibilityNodeInfo.isVisibleToUser());
        sb6.append("; isTextSelectable: ");
        sb6.append(i16 >= 33 ? i.h(accessibilityNodeInfo) : e(8388608));
        sb6.append("; accessibilityDataSensitive: ");
        sb6.append(i16 >= 34 ? j.e(accessibilityNodeInfo) : e(64));
        sb6.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
        if (actionList != null) {
            EmptyList = new ArrayList();
            int size = actionList.size();
            for (int i17 = 0; i17 < size; i17++) {
                EmptyList.add(new f(actionList.get(i17), 0, null, null, null));
            }
        } else {
            EmptyList = Collections.emptyList();
        }
        for (int i18 = 0; i18 < EmptyList.size(); i18++) {
            f fVar = (f) EmptyList.get(i18);
            String strD = d(((AccessibilityNodeInfo.AccessibilityAction) fVar.f258873a).getId());
            if (strD.equals("ACTION_UNKNOWN")) {
                Object obj = fVar.f258873a;
                if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                    strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
                }
            }
            sb6.append(strD);
            if (i18 != EmptyList.size() - 1) {
                sb6.append(", ");
            }
        }
        sb6.append("]");
        return sb6.toString();
    }

    public void u(CharSequence charSequence) {
        int i16 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f258879a;
        if (i16 >= 30) {
            h.c(accessibilityNodeInfo, charSequence);
        } else {
            g.c(accessibilityNodeInfo).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void v(CharSequence charSequence) {
        this.f258879a.setText(charSequence);
    }

    public l(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f258879a = accessibilityNodeInfo;
    }
}
