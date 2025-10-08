package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class g0 implements s65.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f97818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f97819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97820c;

    public g0(j0 j0Var, int i16, BaseFinderFeed baseFinderFeed) {
        this.f97818a = j0Var;
        this.f97819b = i16;
        this.f97820c = baseFinderFeed;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        d0 d0Var = this.f97818a.f98051h;
        if (d0Var != null) {
            d0Var.a(this.f97819b, this.f97820c, view);
        }
    }
}
