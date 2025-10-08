package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class xj implements s65.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fl f128317a;

    public xj(fl flVar) {
        this.f128317a = flVar;
    }

    @Override // s65.d1
    public void a(View view, MotionEvent e16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", "onDoubleClick ...", null);
        ((rd5.t0) rd5.t0.f344539d).B(new wj(this.f128317a));
    }
}
