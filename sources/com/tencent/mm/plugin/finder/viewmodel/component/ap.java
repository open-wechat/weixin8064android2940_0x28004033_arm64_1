package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;

/* loaded from: classes2.dex */
public final class ap implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f125771d;

    public ap(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        this.f125771d = finderImmersiveImageUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fp fpVar = fp.f126389a;
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f125771d;
        c75.s0 s0Var = finderImmersiveImageUIC.f125573p;
        if (s0Var == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sf2.c1 c1Var = (sf2.c1) ((oh5.n) finderImmersiveImageUIC.f125571n).getValue();
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) ((oh5.n) finderImmersiveImageUIC.f125565e).getValue();
        kotlin.jvm.internal.o.f(finderMediaLayout, "access$getMediaLayout(...)");
        fpVar.a(context, c1Var, finderMediaLayout);
    }
}
