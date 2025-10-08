package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f161294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f161295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f161296f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f161297g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f161298h;

    public i(l lVar, View view, Object obj, kotlinx.coroutines.x0 x0Var, Object obj2) {
        this.f161294d = lVar;
        this.f161295e = view;
        this.f161296f = obj;
        this.f161297g = x0Var;
        this.f161298h = obj2;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1");
        l lVar = this.f161294d;
        String strJ = lVar.j();
        StringBuilder sb6 = new StringBuilder("attachedFlow call at=");
        sb6.append(zBooleanValue);
        sb6.append(" view=");
        View view = this.f161295e;
        sb6.append(view.isAttachedToWindow());
        sb6.append(" model=");
        sb6.append(lVar.l(this.f161296f));
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        if (zBooleanValue && view.isAttachedToWindow()) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new h(view, lVar, this.f161298h, viewTreeObserver));
            kotlinx.coroutines.y0.e(this.f161297g, null, 1, null);
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1");
        return f0Var;
    }
}
