package com.tencent.mm.plugin.taskbar.ui.section.weapp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.h3;
import i44.j0;
import td1.a;
import td1.n0;

/* loaded from: classes9.dex */
public class TaskBarSectionMyWeAppRecyclerView extends TaskBarSectionWeAppRecyclerView {
    public TaskBarSectionMyWeAppRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void g1(int i16, n0 n0Var) {
        this.f162808c2.p(n0Var, i16);
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public int getMaxCount() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void m1(h3 h3Var, View view, n0 n0Var, int i16) {
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.o(h3Var, view, n0Var, i16);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void n1(int i16, boolean z16, boolean z17) {
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void o1(float f16, float f17) {
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void p1() {
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.q(2);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView
    public void q1(a aVar) {
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.h(getDataList().get(aVar.getAdapterPosition()), true);
        }
    }

    public TaskBarSectionMyWeAppRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
