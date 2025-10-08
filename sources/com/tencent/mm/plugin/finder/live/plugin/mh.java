package com.tencent.mm.plugin.finder.live.plugin;

import wq4.l92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class mh implements pp2.xa {
    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        l92 req = (l92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFollowGuidePlugin", "[doBlockOpLog] retcode = " + ret.getInteger(1), null);
    }
}
