package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes3.dex */
public final class fi implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ki f106644d;

    public fi(ki kiVar) {
        this.f106644d = kiVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        ki kiVar = this.f106644d;
        com.tencent.mm.sdk.platformtools.m2.j(kiVar.f107178h, "container onViewAttachedToWindow", null);
        if (kiVar.f107184q) {
            kiVar.f107184q = false;
            qd2.t tVar = kiVar.f107177g;
            kotlin.jvm.internal.o.e(tVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.PromoteGameItem");
            qd2.u uVar = (qd2.u) tVar;
            pk0.f0 f0Var = kiVar.f107182o;
            if (f0Var != null) {
                ConstraintLayout constraintLayout = kiVar.f107183p;
                kotlin.jvm.internal.o.f(constraintLayout, "access$getContainer$p(...)");
                kiVar.a(constraintLayout, uVar.f335638v, f0Var);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        ki kiVar = this.f106644d;
        com.tencent.mm.sdk.platformtools.m2.j(kiVar.f107178h, "container onViewDetachedFromWindow", null);
        kiVar.f107184q = true;
        kiVar.f107183p.removeAllViews();
    }
}
