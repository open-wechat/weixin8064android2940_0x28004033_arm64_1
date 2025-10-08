package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class x2 {
    public x2(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(MMFragmentActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = y2.f125358c;
        if (i16 < 5) {
            y2.f125358c = i16 + 1;
        }
        boolean z16 = ((Boolean) y2.f125357b.f319907d).booleanValue() && ((Number) y2.f125357b.f319908e).longValue() != 0 && nt0.kc.c() - ((Number) y2.f125357b.f319908e).longValue() < 200 && y2.f125358c <= (context instanceof FinderHomeUI ? 3 : 1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineShareDialog", "isInShareStatus time interval:" + (nt0.kc.c() - ((Number) y2.f125357b.f319908e).longValue()) + " blockResult:" + z16, null);
        return z16;
    }
}
