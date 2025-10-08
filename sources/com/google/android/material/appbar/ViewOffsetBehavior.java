package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes12.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: d */
    public l f25964d;

    /* renamed from: e */
    public int f25965e;

    public ViewOffsetBehavior() {
        this.f25965e = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
        y(coordinatorLayout, view, i16);
        if (this.f25964d == null) {
            this.f25964d = new l(view);
        }
        l lVar = this.f25964d;
        View view2 = lVar.f25976a;
        lVar.f25977b = view2.getTop();
        lVar.f25978c = view2.getLeft();
        lVar.b();
        int i17 = this.f25965e;
        if (i17 == 0) {
            return true;
        }
        this.f25964d.a(i17);
        this.f25965e = 0;
        return true;
    }

    public int w() {
        l lVar = this.f25964d;
        if (lVar != null) {
            return lVar.f25979d;
        }
        return 0;
    }

    public int x() {
        return w();
    }

    public void y(CoordinatorLayout coordinatorLayout, View view, int i16) {
        coordinatorLayout.t(view, i16);
    }

    public boolean z(int i16) {
        l lVar = this.f25964d;
        if (lVar != null) {
            return lVar.a(i16);
        }
        this.f25965e = i16;
        return false;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25965e = 0;
    }
}
