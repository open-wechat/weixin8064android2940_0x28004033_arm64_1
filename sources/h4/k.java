package h4;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f258877a;

    public k(Object obj) {
        this.f258877a = obj;
    }

    public static k a(int i16, int i17, int i18, int i19, boolean z16, boolean z17) {
        return new k(AccessibilityNodeInfo.CollectionItemInfo.obtain(i16, i17, i18, i19, z16, z17));
    }
}
