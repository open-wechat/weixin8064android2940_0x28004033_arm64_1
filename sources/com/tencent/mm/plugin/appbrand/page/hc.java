package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.view.ViewParent;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class hc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f81629d;

    /* renamed from: e */
    public final /* synthetic */ ic f81630e;

    public hc(ic icVar, View view) {
        this.f81630e = icVar;
        this.f81629d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        View view = this.f81629d;
        if (g4.a1.b(view) && !g4.a1.c(view)) {
            String str = this.f81630e.f81666d.f81321m;
            view.forceLayout();
            ViewParent parent = view.getParent();
            do {
                ((View) parent).forceLayout();
                parent = parent.getParent();
            } while (parent instanceof View);
            if (parent != null) {
                parent.requestLayout();
            }
        }
    }
}
