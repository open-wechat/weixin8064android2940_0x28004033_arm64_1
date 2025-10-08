package h4;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: e */
    public static final f f258860e = new f(1, null);

    /* renamed from: f */
    public static final f f258861f = new f(2, null);

    /* renamed from: g */
    public static final f f258862g;

    /* renamed from: h */
    public static final f f258863h;

    /* renamed from: i */
    public static final f f258864i;

    /* renamed from: j */
    public static final f f258865j;

    /* renamed from: k */
    public static final f f258866k;

    /* renamed from: l */
    public static final f f258867l;

    /* renamed from: m */
    public static final f f258868m;

    /* renamed from: n */
    public static final f f258869n;

    /* renamed from: o */
    public static final f f258870o;

    /* renamed from: p */
    public static final f f258871p;

    /* renamed from: q */
    public static final f f258872q;

    /* renamed from: a */
    public final Object f258873a;

    /* renamed from: b */
    public final int f258874b;

    /* renamed from: c */
    public final Class f258875c;

    /* renamed from: d */
    public final a0 f258876d;

    static {
        new f(4, null);
        new f(8, null);
        f258862g = new f(16, null);
        new f(32, null);
        f258863h = new f(64, null);
        f258864i = new f(128, null);
        f258865j = new f(256, null, t.class);
        f258866k = new f(512, null, t.class);
        new f(1024, null, u.class);
        new f(2048, null, u.class);
        f258867l = new f(4096, null);
        f258868m = new f(8192, null);
        new f(16384, null);
        new f(32768, null);
        new f(65536, null);
        new f(131072, null, y.class);
        new f(262144, null);
        new f(524288, null);
        new f(1048576, null);
        new f(2097152, null, z.class);
        int i16 = Build.VERSION.SDK_INT;
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, w.class);
        f258869n = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        f258870o = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f258871p = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        f258872q = new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new f(i16 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new f(i16 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new f(i16 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new f(i16 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new f(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, x.class);
        new f(i16 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, v.class);
        new f(i16 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new f(i16 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new f(i16 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new f(i16 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new f(i16 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new f(i16 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new f(i16 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new f(i16 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new f(i16 >= 34 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public f(int i16, CharSequence charSequence) {
        this(null, i16, charSequence, null, null);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        Object obj2 = ((f) obj).f258873a;
        Object obj3 = this.f258873a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public int hashCode() {
        Object obj = this.f258873a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("AccessibilityActionCompat: ");
        String strD = l.d(this.f258874b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.f258873a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb6.append(strD);
        return sb6.toString();
    }

    public f(int i16, CharSequence charSequence, Class cls) {
        this(null, i16, charSequence, null, cls);
    }

    public f(Object obj, int i16, CharSequence charSequence, a0 a0Var, Class cls) {
        this.f258874b = i16;
        this.f258876d = a0Var;
        if (obj == null) {
            this.f258873a = new AccessibilityNodeInfo.AccessibilityAction(i16, charSequence);
        } else {
            this.f258873a = obj;
        }
        this.f258875c = cls;
    }
}
