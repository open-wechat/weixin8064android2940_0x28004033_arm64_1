package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Message;

/* loaded from: classes.dex */
public final class bj0 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ lj0 f106111d;

    public bj0(lj0 lj0Var) {
        this.f106111d = lj0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        n82.b viewScope;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 1) {
            aj0.c cVar = this.f106111d.f106920g;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if ((k0Var == null || (viewScope = k0Var.getViewScope()) == null || !kotlinx.coroutines.y0.h(viewScope)) ? false : true) {
                this.f106111d.f107339r = it.arg1;
                lj0 lj0Var = this.f106111d;
                synchronized (lj0Var.f107343v) {
                    if (lj0Var.f107339r < lj0Var.f107343v.size()) {
                        Object obj = lj0Var.f107343v.get(lj0Var.f107339r);
                        kotlin.jvm.internal.o.f(obj, "get(...)");
                        lj0Var.v1((aj0) obj, false);
                    }
                }
                lj0.s1(this.f106111d);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishBannerPlugin", "SCROLL_TO_NEXT_IMG_WHAT but viewScope is not active", null);
            }
        }
        return true;
    }
}
