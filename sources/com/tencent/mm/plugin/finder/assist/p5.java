package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class p5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f96980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f96981b;

    public p5(Activity activity, di5.a aVar) {
        this.f96980a = activity;
        this.f96981b = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        bv4.m mVarC = bv4.n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((j0) mVarC).Jg(this.f96980a, null);
        di5.a aVar = this.f96981b;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
