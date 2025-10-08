package com.tencent.mm.xcompat.recyclerview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes14.dex */
public class a2 extends g4.c {

    /* renamed from: e */
    public final RecyclerView f201073e;

    /* renamed from: f */
    public final z1 f201074f;

    public a2(RecyclerView recyclerView) {
        this.f201073e = recyclerView;
        z1 z1Var = this.f201074f;
        if (z1Var != null) {
            this.f201074f = z1Var;
        } else {
            this.f201074f = new z1(this);
        }
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = this.f201073e;
            if (!recyclerView.A || recyclerView.I || recyclerView.f201016h.g()) {
                return;
            }
            RecyclerView recyclerView2 = (RecyclerView) view;
            if (recyclerView2.getLayoutManager() != null) {
                e0 e0Var = (e0) recyclerView2.getLayoutManager();
                RecyclerView recyclerView3 = e0Var.f201144b;
                n1 n1Var = recyclerView3.f201014f;
                if (accessibilityEvent != null) {
                    accessibilityEvent.setScrollable(recyclerView3.canScrollVertically(1) || e0Var.f201144b.canScrollVertically(-1) || e0Var.f201144b.canScrollHorizontally(-1) || e0Var.f201144b.canScrollHorizontally(1));
                    u0 u0Var = e0Var.f201144b.f201029s;
                    if (u0Var != null) {
                        accessibilityEvent.setItemCount(u0Var.a());
                    }
                }
                if (e0Var.h() > 0) {
                    accessibilityEvent.setFromIndex(e0Var.N());
                    View viewP = e0Var.P(e0Var.h() - 1, -1, false, true);
                    accessibilityEvent.setToIndex(viewP != null ? e0Var.o(viewP) : -1);
                }
            }
        }
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        RecyclerView recyclerView = this.f201073e;
        if ((!recyclerView.A || recyclerView.I || recyclerView.f201016h.g()) || recyclerView.getLayoutManager() == null) {
            return;
        }
        g1 layoutManager = recyclerView.getLayoutManager();
        n1 n1Var = layoutManager.f201144b.f201014f;
        com.tencent.mm.xcompat.viewpager2.widget.n nVar = (com.tencent.mm.xcompat.viewpager2.widget.n) layoutManager;
        if (nVar.f201144b.canScrollVertically(-1) || nVar.f201144b.canScrollHorizontally(-1)) {
            lVar.a(8192);
            lVar.t(true);
        }
        if (nVar.f201144b.canScrollVertically(1) || nVar.f201144b.canScrollHorizontally(1)) {
            lVar.a(4096);
            lVar.t(true);
        }
        lVar.f258879a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(-1, -1, false, 0));
        nVar.A.f201373z.getClass();
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        int iN;
        int iL;
        int i17;
        int i18;
        if (super.performAccessibilityAction(view, i16, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f201073e;
        if ((!recyclerView.A || recyclerView.I || recyclerView.f201016h.g()) || recyclerView.getLayoutManager() == null) {
            return false;
        }
        g1 layoutManager = recyclerView.getLayoutManager();
        n1 n1Var = layoutManager.f201144b.f201014f;
        com.tencent.mm.xcompat.viewpager2.widget.n nVar = (com.tencent.mm.xcompat.viewpager2.widget.n) layoutManager;
        nVar.A.f201373z.getClass();
        if (nVar.f201144b != null) {
            int iHeight = nVar.f201155m;
            int iWidth = nVar.f201154l;
            Rect rect = new Rect();
            if (nVar.f201144b.getMatrix().isIdentity() && nVar.f201144b.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i16 == 4096) {
                iN = nVar.f201144b.canScrollVertically(1) ? (iHeight - nVar.n()) - nVar.k() : 0;
                if (nVar.f201144b.canScrollHorizontally(1)) {
                    iL = (iWidth - nVar.l()) - nVar.m();
                    i17 = iN;
                    i18 = iL;
                }
                i17 = iN;
                i18 = 0;
            } else if (i16 != 8192) {
                i18 = 0;
                i17 = 0;
            } else {
                iN = nVar.f201144b.canScrollVertically(-1) ? -((iHeight - nVar.n()) - nVar.k()) : 0;
                if (nVar.f201144b.canScrollHorizontally(-1)) {
                    iL = -((iWidth - nVar.l()) - nVar.m());
                    i17 = iN;
                    i18 = iL;
                }
                i17 = iN;
                i18 = 0;
            }
            if (i17 != 0 || i18 != 0) {
                nVar.f201144b.d0(i18, i17, null, Integer.MIN_VALUE, true);
                return true;
            }
        }
        return false;
    }
}
