package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class ek {
    public ek(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(MMFragmentActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder("isInShareStatus time interval:");
        long jC = nt0.kc.c();
        oh5.l lVar = fk.F;
        sb6.append(jC - ((Number) lVar.f319908e).longValue());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineShareDialog", sb6.toString(), null);
        return ((Boolean) lVar.f319907d).booleanValue() && ((Number) lVar.f319908e).longValue() != 0 && nt0.kc.c() - ((Number) lVar.f319908e).longValue() < 500;
    }
}
