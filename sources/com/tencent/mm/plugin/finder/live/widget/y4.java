package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class y4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f113678d;

    public y4(a5 a5Var) {
        this.f113678d = a5Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        a5 a5Var = this.f113678d;
        v72.a aVar = a5Var.f111220m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar.f379589e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        v72.a aVar2 = a5Var.f111220m;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int measuredHeight = aVar2.f379589e.getMeasuredHeight();
        v72.a aVar3 = a5Var.f111220m;
        if (aVar3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar3.f379587c.getLayoutParams().height = measuredHeight;
        v72.a aVar4 = a5Var.f111220m;
        if (aVar4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar4.f379587c.requestLayout();
        v72.a aVar5 = a5Var.f111220m;
        if (aVar5 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar5.f379592h.setSwitchListener(new s4(a5Var));
        v72.a aVar6 = a5Var.f111220m;
        if (aVar6 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        MMSwitchBtn mMSwitchBtn = aVar6.f379592h;
        kotlin.jvm.internal.o.d(mMSwitchBtn);
        s65.a1.h(mMSwitchBtn, new t4(a5Var));
        v72.a aVar7 = a5Var.f111220m;
        if (aVar7 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar7.f379593i.setSwitchListener(new u4(a5Var));
        v72.a aVar8 = a5Var.f111220m;
        if (aVar8 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        MMSwitchBtn mMSwitchBtn2 = aVar8.f379593i;
        kotlin.jvm.internal.o.d(mMSwitchBtn2);
        s65.a1.h(mMSwitchBtn2, new v4(a5Var));
        v72.a aVar9 = a5Var.f111220m;
        if (aVar9 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar9.f379594j.setSwitchListener(new w4(a5Var));
        v72.a aVar10 = a5Var.f111220m;
        if (aVar10 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        MMSwitchBtn mMSwitchBtn3 = aVar10.f379594j;
        kotlin.jvm.internal.o.d(mMSwitchBtn3);
        s65.a1.h(mMSwitchBtn3, new x4(a5Var));
        a5.w(a5Var);
    }
}
