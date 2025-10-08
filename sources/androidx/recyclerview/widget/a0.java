package androidx.recyclerview.widget;

import java.util.Comparator;

/* loaded from: classes14.dex */
public final class a0 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        g0 g0Var = (g0) obj;
        g0 g0Var2 = (g0) obj2;
        int i16 = g0Var.f7738a - g0Var2.f7738a;
        return i16 == 0 ? g0Var.f7739b - g0Var2.f7739b : i16;
    }
}
