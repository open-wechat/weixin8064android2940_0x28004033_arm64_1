package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.xcompat.viewpager2.widget.ViewPager2;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class z1 extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final a2 f201350e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f201351f = new WeakHashMap();

    public z1(a2 a2Var) {
        this.f201350e = a2Var;
    }

    @Override // g4.c
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        return cVar != null ? cVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // g4.c
    public h4.p getAccessibilityNodeProvider(View view) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        return cVar != null ? cVar.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        if (cVar != null) {
            cVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        a2 a2Var = this.f201350e;
        RecyclerView recyclerView = a2Var.f201073e;
        if (!(!recyclerView.A || recyclerView.I || recyclerView.f201016h.g())) {
            RecyclerView recyclerView2 = a2Var.f201073e;
            if (recyclerView2.getLayoutManager() != null) {
                g1 layoutManager = recyclerView2.getLayoutManager();
                layoutManager.getClass();
                y1 y1VarK = RecyclerView.K(view);
                if (y1VarK != null && !y1VarK.r() && !layoutManager.f201143a.j(y1VarK.f201325d)) {
                    n1 n1Var = layoutManager.f201144b.f201014f;
                    ViewPager2 viewPager2 = ((com.tencent.mm.xcompat.viewpager2.widget.s) ((com.tencent.mm.xcompat.viewpager2.widget.n) layoutManager).A.f201373z).f201405d;
                    lVar.o(h4.k.a(viewPager2.getOrientation() == 1 ? viewPager2.f201360m.o(view) : 0, 1, viewPager2.getOrientation() == 0 ? viewPager2.f201360m.o(view) : 0, 1, false, false));
                }
                g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
                if (cVar != null) {
                    cVar.onInitializeAccessibilityNodeInfo(view, lVar);
                    return;
                } else {
                    super.onInitializeAccessibilityNodeInfo(view, lVar);
                    return;
                }
            }
        }
        super.onInitializeAccessibilityNodeInfo(view, lVar);
    }

    @Override // g4.c
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        if (cVar != null) {
            cVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // g4.c
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(viewGroup);
        return cVar != null ? cVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        a2 a2Var = this.f201350e;
        RecyclerView recyclerView = a2Var.f201073e;
        if (!(!recyclerView.A || recyclerView.I || recyclerView.f201016h.g())) {
            RecyclerView recyclerView2 = a2Var.f201073e;
            if (recyclerView2.getLayoutManager() != null) {
                g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
                if (cVar != null) {
                    if (cVar.performAccessibilityAction(view, i16, bundle)) {
                        return true;
                    }
                } else if (super.performAccessibilityAction(view, i16, bundle)) {
                    return true;
                }
                n1 n1Var = recyclerView2.getLayoutManager().f201144b.f201014f;
                return false;
            }
        }
        return super.performAccessibilityAction(view, i16, bundle);
    }

    @Override // g4.c
    public void sendAccessibilityEvent(View view, int i16) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        if (cVar != null) {
            cVar.sendAccessibilityEvent(view, i16);
        } else {
            super.sendAccessibilityEvent(view, i16);
        }
    }

    @Override // g4.c
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        g4.c cVar = (g4.c) ((WeakHashMap) this.f201351f).get(view);
        if (cVar != null) {
            cVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
