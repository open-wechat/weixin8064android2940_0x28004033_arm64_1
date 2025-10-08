package com.tencent.mm.accessibility.base;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ListView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import di5.a;
import di5.l;
import hi5.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.net.HttpNegotiateConstants;
import wk5.n0;

@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\f\u001a\u00020\u0006*\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\n\u001a\u0018\u0010\u000f\u001a\u00020\u0006*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r\u001a\n\u0010\u0011\u001a\u00020\u0010*\u00020\t\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\t\u001a\n\u0010\u0013\u001a\u00020\u0010*\u00020\t\u001a\n\u0010\u0014\u001a\u00020\u0010*\u00020\t\u001a\n\u0010\u0016\u001a\u00020\u0006*\u00020\u0015\u001a\n\u0010\u0017\u001a\u00020\u0006*\u00020\u0015\u001a\u0012\u0010\u001a\u001a\u00020\u0006*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018\u001a\u0012\u0010\u001b\u001a\u00020\u0006*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018\u001a\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0015H\u0002\"&\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b&\u0010%\u00a8\u0006'"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "", "outsideInt", "insideInt", "data", "Loh5/f0;", "putData", "(Ljava/util/Map;IILjava/lang/Object;)V", "Landroid/view/View;", "Lkotlin/Function1;", "visitor", "visitChild", "Lkotlin/Function0;", "invoke", "postIfNeed", "", "isList", "canDelegateOnInflate", HttpNegotiateConstants.KEY_CAN_DELEGATE, "isComposeView", "Landroid/view/accessibility/AccessibilityNodeInfo;", "disable", "clearInfo", "Landroid/content/Context;", "context", "recordText", "toFakeInfo", "", "key", "info", "recordAccInfo", "", "Lcom/tencent/mm/accessibility/base/AccInfo;", "infoMap", "Ljava/util/Map;", "PerPoolMaxSize", "I", "PerPoolMinSize", "plugin-autoaccessibility_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MapExpandKt {
    private static final int PerPoolMaxSize = 1000;
    private static final int PerPoolMinSize = 5;
    private static final Map<String, List<AccInfo>> infoMap = new LinkedHashMap();

    public static final boolean canDelegate(View view) {
        o.g(view, "<this>");
        return (isList(view) || isComposeView(view)) ? false : true;
    }

    public static final boolean canDelegateOnInflate(View view) {
        o.g(view, "<this>");
        if (isList(view)) {
            return false;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        return ((viewGroup != null && isList(viewGroup)) || isComposeView(view)) ? false : true;
    }

    public static final void clearInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        o.g(accessibilityNodeInfo, "<this>");
        accessibilityNodeInfo.setViewIdResourceName("");
        accessibilityNodeInfo.setText("");
        accessibilityNodeInfo.setContentDescription("");
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText("");
        }
    }

    public static final void disable(AccessibilityNodeInfo accessibilityNodeInfo) {
        o.g(accessibilityNodeInfo, "<this>");
        accessibilityNodeInfo.setText("");
        accessibilityNodeInfo.setContentDescription("");
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText("");
        }
        accessibilityNodeInfo.setCheckable(false);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        accessibilityNodeInfo.setFocusable(false);
    }

    public static final boolean isComposeView(View view) {
        o.g(view, "<this>");
        return n0.y(view.getClass().getSimpleName(), "AndroidComposeView", false);
    }

    public static final boolean isList(View view) {
        o.g(view, "<this>");
        return (view instanceof ListView) || (view instanceof RecyclerView);
    }

    public static final void postIfNeed(View view, final a invoke) {
        o.g(view, "<this>");
        o.g(invoke, "invoke");
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            view.post(new Runnable() { // from class: com.tencent.mm.accessibility.base.MapExpandKt.postIfNeed.1
                @Override // java.lang.Runnable
                public final void run() {
                    invoke.invoke();
                }
            });
        } else {
            invoke.invoke();
        }
    }

    public static final <T> void putData(Map<Integer, Map<Integer, T>> map, int i16, int i17, T t16) {
        o.g(map, "<this>");
        if (map.get(Integer.valueOf(i16)) == null) {
            map.put(Integer.valueOf(i16), new LinkedHashMap());
        }
        Integer numValueOf = Integer.valueOf(i17);
        Map<Integer, T> map2 = map.get(Integer.valueOf(i16));
        o.d(map2);
        map2.put(numValueOf, t16);
    }

    private static final void recordAccInfo(String str, AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        String string3;
        Map<String, List<AccInfo>> map = infoMap;
        if (!map.containsKey(str)) {
            map.put(str, new ArrayList());
        }
        List<AccInfo> list = map.get(str);
        if (list == null) {
            return;
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str2 = "";
        if (contentDescription == null || (string = contentDescription.toString()) == null) {
            string = "";
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName == null) {
            viewIdResourceName = "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string2 = text.toString()) == null) {
            string2 = "";
        }
        AccInfo accInfo = new AccInfo(viewIdResourceName, string2, string);
        if (Build.VERSION.SDK_INT >= 26) {
            CharSequence hintText = accessibilityNodeInfo.getHintText();
            if (hintText != null && (string3 = hintText.toString()) != null) {
                str2 = string3;
            }
            accInfo.setHintText(str2);
        }
        list.add(accInfo);
        if (list.size() >= 1000) {
            map.put(str, list.subList(0, 500));
        }
    }

    public static final void recordText(AccessibilityNodeInfo accessibilityNodeInfo, Context context) {
        o.g(accessibilityNodeInfo, "<this>");
        o.g(context, "context");
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || contentDescription.length() == 0) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null || text.length() == 0) {
                return;
            }
        }
        recordAccInfo(context.getClass().getName(), accessibilityNodeInfo);
    }

    public static final void toFakeInfo(AccessibilityNodeInfo accessibilityNodeInfo, Context context) {
        o.g(accessibilityNodeInfo, "<this>");
        o.g(context, "context");
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        boolean z16 = true;
        if (contentDescription == null || contentDescription.length() == 0) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text != null && text.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
        }
        List<AccInfo> arrayList = infoMap.get(context.getClass().getName());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() <= 5) {
            clearInfo(accessibilityNodeInfo);
            return;
        }
        AccInfo accInfo = (AccInfo) ph5.n0.Y(arrayList, e.f262034d.e(0, arrayList.size()));
        if (accInfo != null) {
            accessibilityNodeInfo.setContentDescription(accInfo.getContentDescription());
            accessibilityNodeInfo.setText(accInfo.getText());
            accessibilityNodeInfo.setViewIdResourceName(accInfo.getViewIdResourceName());
            if (Build.VERSION.SDK_INT >= 26) {
                accessibilityNodeInfo.setHintText(accInfo.getHintText());
            }
        }
    }

    public static final void visitChild(View view, l visitor) {
        o.g(view, "<this>");
        o.g(visitor, "visitor");
        visitor.invoke(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    visitChild(childAt, visitor);
                }
            }
        }
    }
}
