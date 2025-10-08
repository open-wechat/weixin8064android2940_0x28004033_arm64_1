package com.google.android.material.appbar;

import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final CoordinatorLayout f25973d;

    /* renamed from: e */
    public final View f25974e;

    /* renamed from: f */
    public final /* synthetic */ HeaderBehavior f25975f;

    public k(HeaderBehavior headerBehavior, CoordinatorLayout coordinatorLayout, View view) {
        this.f25975f = headerBehavior;
        this.f25973d = coordinatorLayout;
        this.f25974e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        HeaderBehavior headerBehavior;
        OverScroller overScroller;
        View view = this.f25974e;
        if (view == null || (overScroller = (headerBehavior = this.f25975f).f25954g) == null) {
            return;
        }
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        CoordinatorLayout coordinatorLayout = this.f25973d;
        if (!zComputeScrollOffset) {
            headerBehavior.D(coordinatorLayout, view);
            return;
        }
        headerBehavior.E(coordinatorLayout, view, headerBehavior.f25954g.getCurrY());
        WeakHashMap weakHashMap = o1.f235921a;
        x0.m(view, this);
    }
}
