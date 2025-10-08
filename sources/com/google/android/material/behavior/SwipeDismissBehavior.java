package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.k;
import androidx.customview.widget.l;
import n9.b;

/* loaded from: classes12.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: d, reason: collision with root package name */
    public l f25984d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f25985e;

    /* renamed from: f, reason: collision with root package name */
    public int f25986f = 2;

    /* renamed from: g, reason: collision with root package name */
    public final float f25987g = 0.5f;

    /* renamed from: h, reason: collision with root package name */
    public float f25988h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f25989i = 0.5f;

    /* renamed from: m, reason: collision with root package name */
    public final k f25990m = new b(this);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean e(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zQ = this.f25985e;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zQ = coordinatorLayout.q(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f25985e = zQ;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f25985e = false;
        }
        if (!zQ) {
            return false;
        }
        if (this.f25984d == null) {
            this.f25984d = new l(coordinatorLayout.getContext(), coordinatorLayout, this.f25990m);
        }
        return this.f25984d.t(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        l lVar = this.f25984d;
        if (lVar == null) {
            return false;
        }
        lVar.m(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
