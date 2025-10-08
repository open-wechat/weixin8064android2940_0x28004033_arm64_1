package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g4.a1;
import g4.o1;
import java.util.ArrayList;
import java.util.WeakHashMap;
import t9.a;

/* loaded from: classes12.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: d */
    public int f26258d;

    public ExpandableBehavior() {
        this.f26258d = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean b(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i16;
        Object obj = (a) view2;
        boolean z16 = ((FloatingActionButton) obj).f26135u.f362434b;
        if (!(!z16 ? this.f26258d != 1 : !((i16 = this.f26258d) == 0 || i16 == 2))) {
            return false;
        }
        this.f26258d = z16 ? 1 : 2;
        return w((View) obj, view, z16, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
        a aVar;
        int i17;
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(view)) {
            ArrayList arrayList = (ArrayList) coordinatorLayout.l(view);
            int size = arrayList.size();
            int i18 = 0;
            while (true) {
                if (i18 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayList.get(i18);
                if (b(coordinatorLayout, view, view2)) {
                    aVar = (a) view2;
                    break;
                }
                i18++;
            }
            if (aVar != null) {
                boolean z16 = ((FloatingActionButton) aVar).f26135u.f362434b;
                if (!z16 ? this.f26258d != 1 : !((i17 = this.f26258d) == 0 || i17 == 2)) {
                    int i19 = z16 ? 1 : 2;
                    this.f26258d = i19;
                    view.getViewTreeObserver().addOnPreDrawListener(new fa.a(this, view, i19, aVar));
                }
            }
        }
        return false;
    }

    public abstract boolean w(View view, View view2, boolean z16, boolean z17);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26258d = 0;
    }
}
