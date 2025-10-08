package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;

/* loaded from: classes2.dex */
public final class tp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f127937d;

    public tp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        this.f127937d = finderImmersiveVideoUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fp fpVar = fp.f126389a;
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f127937d;
        c75.s0 s0Var = finderImmersiveVideoUIC.f125587q;
        if (s0Var == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sf2.r1 r1Var = (sf2.r1) ((oh5.n) finderImmersiveVideoUIC.f125586p).getValue();
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) ((oh5.n) finderImmersiveVideoUIC.f125578e).getValue();
        kotlin.jvm.internal.o.f(finderMediaLayout, "access$getMediaLayout(...)");
        fpVar.a(context, r1Var, finderMediaLayout);
    }
}
