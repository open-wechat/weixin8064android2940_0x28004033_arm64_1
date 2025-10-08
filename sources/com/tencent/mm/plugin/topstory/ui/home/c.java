package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        return "k1kExposeTab-" + i16;
    }

    public final boolean b(int i16) {
        r4 r4VarI = r4.I("MicroMsg.TopStoryDataUIC", 2, null);
        kotlin.jvm.internal.o.f(r4VarI, "getMMKV(...)");
        return r4VarI.getBoolean(a(i16), false);
    }
}
