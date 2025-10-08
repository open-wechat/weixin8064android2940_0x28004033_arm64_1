package n5;

import java.util.HashMap;

/* loaded from: classes12.dex */
public abstract class e2 extends h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f308775a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    public static int b(m1 m1Var, int i16) {
        int[] iArr;
        if (m1Var == null || (iArr = (int[]) ((HashMap) m1Var.f308817a).get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i16];
    }
}
