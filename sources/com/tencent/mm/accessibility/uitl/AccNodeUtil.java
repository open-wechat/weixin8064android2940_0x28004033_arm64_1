package com.tencent.mm.accessibility.uitl;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.i3;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.accessibility.core.MMAccTouchListenerWrap;
import com.tencent.mm.accessibility.core.MMAccessibilityDelegateWrap;
import com.tencent.mm.sdk.platformtools.m2;
import g4.c;
import g4.o1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/accessibility/uitl/AccNodeUtil;", "", "Landroid/view/accessibility/AccessibilityNodeInfo;", "originNode", "target", "Loh5/f0;", "copy", "Landroid/view/View;", "view", "checkDelegate", "doDelegateTouch", "Landroid/view/View$AccessibilityDelegate;", "getOriginDelegate", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccNodeUtil {
    public static final int $stable = 0;
    public static final AccNodeUtil INSTANCE = new AccNodeUtil();
    private static final String TAG = "MicroMsg.Acc.AccNodeUtil";

    private AccNodeUtil() {
    }

    public final void checkDelegate(View view) {
        o.g(view, "view");
        if (MapExpandKt.canDelegate(view)) {
            try {
                try {
                    if (view.getAccessibilityDelegate() == null) {
                        view.setAccessibilityDelegate(new MMAccessibilityDelegateWrap(null, 1, null));
                    } else {
                        View.AccessibilityDelegate originDelegate = getOriginDelegate(view);
                        if (originDelegate != null && !(originDelegate instanceof MMAccessibilityDelegateWrap)) {
                            view.setAccessibilityDelegate(new MMAccessibilityDelegateWrap(originDelegate));
                        }
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                Object obj = View.class.getDeclaredField("mAccessibilityDelegate").get(view);
                if ((obj instanceof View.AccessibilityDelegate ? (View.AccessibilityDelegate) obj : null) == null) {
                    view.setAccessibilityDelegate(new MMAccessibilityDelegateWrap(null, 1, null));
                    return;
                }
                View.AccessibilityDelegate originDelegate2 = getOriginDelegate(view);
                if (originDelegate2 == null || (originDelegate2 instanceof MMAccessibilityDelegateWrap)) {
                    return;
                }
                view.setAccessibilityDelegate(new MMAccessibilityDelegateWrap(originDelegate2));
            }
        }
    }

    public final void copy(AccessibilityNodeInfo originNode, AccessibilityNodeInfo target) {
        o.g(originNode, "originNode");
        o.g(target, "target");
        target.setContentDescription(originNode.getContentDescription());
        target.setClassName(originNode.getClassName());
        target.setCheckable(originNode.isCheckable());
        target.setChecked(originNode.isChecked());
        target.setClickable(originNode.isClickable());
        target.setLongClickable(originNode.isLongClickable());
        target.setFocusable(originNode.isFocusable());
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = originNode.getActionList();
        o.f(actionList, "getActionList(...)");
        Iterator<T> it = actionList.iterator();
        while (it.hasNext()) {
            target.addAction((AccessibilityNodeInfo.AccessibilityAction) it.next());
        }
    }

    public final void doDelegateTouch(View view) {
        o.g(view, "view");
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getListenerInfo", new Class[0]);
            o.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            Field declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");
            o.f(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(declaredMethod.invoke(view, new Object[0]));
            View.OnTouchListener onTouchListener = obj instanceof View.OnTouchListener ? (View.OnTouchListener) obj : null;
            if (onTouchListener == null) {
                view.setOnTouchListener(new MMAccTouchListenerWrap(null, 1, null));
            } else {
                if (onTouchListener instanceof MMAccTouchListenerWrap) {
                    return;
                }
                view.setOnTouchListener(new MMAccTouchListenerWrap(onTouchListener));
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "throw in view(%s)", IdUtil.INSTANCE.getName(view.getId()));
        }
    }

    public final View.AccessibilityDelegate getOriginDelegate(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o.g(view, "view");
        c cVarE = o1.e(view);
        if (cVarE == null) {
            return null;
        }
        if (cVarE instanceof i3) {
            Field declaredField = i3.class.getDeclaredField("mOriginalItemDelegates");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cVarE);
            WeakHashMap weakHashMap = obj instanceof WeakHashMap ? (WeakHashMap) obj : null;
            Object obj2 = weakHashMap != null ? weakHashMap.get(view) : null;
            c cVar = obj2 instanceof c ? (c) obj2 : null;
            if (cVar != null) {
                cVarE = cVar;
            }
        }
        Field declaredField2 = c.class.getDeclaredField("mOriginalDelegate");
        declaredField2.setAccessible(true);
        Object obj3 = declaredField2.get(cVarE);
        if (obj3 instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj3;
        }
        return null;
    }
}
