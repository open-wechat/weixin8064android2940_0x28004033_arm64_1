package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import com.tencent.mm.R;
import fa.g;
import g4.o1;
import g4.x0;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import m9.h;
import m9.j;

/* loaded from: classes12.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: m, reason: collision with root package name */
    public Map f26266m;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public g C(Context context, boolean z16) {
        int i16 = z16 ? R.animator.f34818p : R.animator.f34817o;
        g gVar = new g();
        gVar.f227583a = h.b(context, i16);
        gVar.f227584b = new j(17, 0.0f, 0.0f);
        return gVar;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public boolean w(View view, View view2, boolean z16, boolean z17) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z16) {
                this.f26266m = new HashMap(childCount);
            }
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = coordinatorLayout.getChildAt(i16);
                boolean z18 = (childAt.getLayoutParams() instanceof c) && (((c) childAt.getLayoutParams()).f6681a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z18) {
                    if (z16) {
                        ((HashMap) this.f26266m).put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = o1.f235921a;
                        x0.s(childAt, 4);
                    } else {
                        Map map = this.f26266m;
                        if (map != null && ((HashMap) map).containsKey(childAt)) {
                            int iIntValue = ((Integer) ((HashMap) this.f26266m).get(childAt)).intValue();
                            WeakHashMap weakHashMap2 = o1.f235921a;
                            x0.s(childAt, iIntValue);
                        }
                    }
                }
            }
            if (!z16) {
                this.f26266m = null;
            }
        }
        super.w(view, view2, z16, z17);
        return true;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
