package com.tencent.mm.plugin.multitask.ui.panel;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gw4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n93.a;
import q93.j;
import q93.k;
import r93.v;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/multitask/ui/panel/OverScrollMultiTaskVerticalBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "<init>", "()V", "ui-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OverScrollMultiTaskVerticalBehavior extends CoordinatorLayout.Behavior<WxRecyclerView> {

    /* renamed from: d */
    public a f141771d;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void m(CoordinatorLayout coordinatorLayout, View view, View target, int i16, int i17, int i18, int i19, int i26) {
        WxRecyclerView child = (WxRecyclerView) view;
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        if (child != target) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = child.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.y() == (child.getAdapter() != null ? r4.getItemCount() : -1) - 1 || linearLayoutManager.w() == 0) {
            if (i19 > 0 && i26 == 0) {
                child.getTranslationY();
                child.animate().cancel();
                child.setTranslationY(child.getTranslationY() - (i19 / 2));
                a aVar = this.f141771d;
                if (aVar != null) {
                    ((v) aVar).a();
                    return;
                }
                return;
            }
            if (i19 >= 0 || i26 != 0) {
                return;
            }
            child.getTranslationY();
            child.animate().cancel();
            child.setTranslationY(child.getTranslationY() - (i19 / 2));
            a aVar2 = this.f141771d;
            if (aVar2 != null) {
                ((v) aVar2).a();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(CoordinatorLayout coordinatorLayout, View view, View directTargetChild, View target, int i16, int i17) {
        WxRecyclerView child = (WxRecyclerView) view;
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(directTargetChild, "directTargetChild");
        o.g(target, "target");
        return child == target && (i16 & 2) != 0 && i17 == 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void u(CoordinatorLayout coordinatorLayout, View view, View target, int i16) {
        WxRecyclerView child = (WxRecyclerView) view;
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        if (i16 != 0) {
            return;
        }
        if (child.getTranslationY() < 0.0f) {
            child.getTranslationY();
            b.b(child).m(0.0f).j(new j(this)).k();
        } else if (child.getTranslationY() > 0.0f) {
            child.getTranslationY();
            b.b(child).m(0.0f).j(new k(this)).k();
        }
    }
}
