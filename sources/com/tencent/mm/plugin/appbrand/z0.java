package com.tencent.mm.plugin.appbrand;

import android.view.View;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes8.dex */
public final class z0 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ b1 f86920d;

    public z0(b1 b1Var) {
        this.f86920d = b1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        LifecycleScope lifecycleScope = this.f86920d.f72343a.P;
        kotlin.jvm.internal.o.d(lifecycleScope);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new y0(this.f86920d, null), 2, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }
}
