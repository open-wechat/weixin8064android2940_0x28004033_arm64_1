package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public abstract class g5 {

    /* renamed from: a, reason: collision with root package name */
    public View f86210a;

    public g5(e5 e5Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final View a(View view) {
        View view2 = this.f86210a;
        if (view2 != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(view2)) {
                return this.f86210a;
            }
        }
        if (view != null) {
            WeakHashMap weakHashMap2 = g4.o1.f235921a;
            if (g4.a1.b(view)) {
                for (View parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                    View view3 = parent;
                    if (c(view3)) {
                        View viewB = b(view3);
                        this.f86210a = viewB;
                        return viewB;
                    }
                }
            }
        }
        return null;
    }

    public abstract View b(View view);

    public abstract boolean c(View view);
}
