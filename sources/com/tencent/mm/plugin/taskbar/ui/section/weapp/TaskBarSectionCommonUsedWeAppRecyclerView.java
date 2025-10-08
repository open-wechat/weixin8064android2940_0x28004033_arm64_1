package com.tencent.mm.plugin.taskbar.ui.section.weapp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.feature.appbrand.support.c0;
import com.tencent.mm.plugin.appbrand.appusage.j0;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopDragView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import i44.k;
import td1.n0;
import wq4.w20;
import yr.j;

/* loaded from: classes9.dex */
public class TaskBarSectionCommonUsedWeAppRecyclerView extends TaskBarSectionWeAppRecyclerView {
    public TaskBarSectionCommonUsedWeAppRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void g1(int i16, n0 n0Var) {
        this.f162808c2.r(n0Var, i16);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public int getMaxCount() {
        ((c0) ((j) bv4.n0.c(j.class))).getClass();
        int i16 = j0.f72062a;
        if (i16 == 0) {
            w20 w20VarB = j0.b();
            i16 = w20VarB != null ? w20VarB.f413085e : 0;
            j0.f72062a = i16;
        }
        return i16 == 1 ? 4 : 8;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void h1() {
        super.h1();
        ((DragFeatureView) this.f162811f2).e(true);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void j1() {
        setItemAnimator(new k());
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void m1(h3 h3Var, View view, n0 n0Var, int i16) {
        i44.j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.o(h3Var, view, n0Var, i16);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void n1(int i16, boolean z16, boolean z17) {
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void o1(float f16, float f17) {
        AppBrandDesktopDragView appBrandDesktopDragView = (AppBrandDesktopDragView) this.f162811f2;
        this.f162807b2 = appBrandDesktopDragView.c(f16, f17) && appBrandDesktopDragView.d(f16);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void p1() {
        i44.j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.q(7);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public boolean s1() {
        i44.j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            return j0Var.j();
        }
        return true;
    }

    public TaskBarSectionCommonUsedWeAppRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
