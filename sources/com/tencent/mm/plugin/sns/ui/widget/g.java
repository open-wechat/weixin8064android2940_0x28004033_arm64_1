package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes4.dex */
public final class g implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f161273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f161274e;

    public g(l lVar, Object obj) {
        this.f161273d = lVar;
        this.f161274e = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        SnsMethodCalculate.markStartTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$onAttachStateChangeListener$1");
        kotlin.jvm.internal.o.g(v16, "v");
        l lVar = this.f161273d;
        Object objI = lVar.i();
        com.tencent.mm.sdk.platformtools.m2.j(lVar.j(), "onViewAttachedToWindow: model = " + lVar.l(objI) + " v = " + v16, null);
        SnsMethodCalculate.markStartTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        kotlinx.coroutines.flow.i2 i2Var = lVar.f161333n;
        SnsMethodCalculate.markEndTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        ((g3) i2Var).i(Boolean.TRUE);
        SnsMethodCalculate.markStartTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$onAttachStateChangeListener$1");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$onAttachStateChangeListener$1");
        kotlin.jvm.internal.o.g(v16, "v");
        l lVar = this.f161273d;
        Object objI = lVar.i();
        com.tencent.mm.sdk.platformtools.m2.j(lVar.j(), "onViewDetachedFromWindow: model = " + lVar.l(objI) + " v = " + v16, null);
        SnsMethodCalculate.markStartTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        kotlinx.coroutines.flow.i2 i2Var = lVar.f161333n;
        SnsMethodCalculate.markEndTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        ((g3) i2Var).i(Boolean.FALSE);
        SnsMethodCalculate.markStartTimeMs("access$setHasBindAfterDetach$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        lVar.f161328i = false;
        SnsMethodCalculate.markEndTimeMs("access$setHasBindAfterDetach$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markStartTimeMs("access$setAttachStateChangeListenerHasSet$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        lVar.f161331l = false;
        SnsMethodCalculate.markEndTimeMs("access$setAttachStateChangeListenerHasSet$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        View viewM = lVar.m();
        if (viewM != null) {
            viewM.removeOnAttachStateChangeListener(this);
        }
        if (objI == null) {
            objI = this.f161274e;
        }
        lVar.p(objI);
        kotlinx.coroutines.x0 x0VarH = lVar.h();
        if (x0VarH != null) {
            kotlinx.coroutines.y0.c(x0VarH, null);
        }
        SnsMethodCalculate.markStartTimeMs("setItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        lVar.f161325f = null;
        SnsMethodCalculate.markEndTimeMs("setItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$onAttachStateChangeListener$1");
    }
}
