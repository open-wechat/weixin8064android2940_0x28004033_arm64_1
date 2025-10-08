package com.tencent.mm.app;

import android.util.Pair;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final /* synthetic */ class q3$$j implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        ArrayList arrayList = new ArrayList();
        ((com.tencent.mm.plugin.magicbrush.i6) ((j23.m) bv4.n0.c(j23.m.class))).getClass();
        u33.j.f().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPkgLogic", "getMagicPkgVersion:%s", u33.j.f369578b);
        String str = u33.j.f369578b;
        kotlin.jvm.internal.o.f(str, "getMagicPkgVersion(...)");
        arrayList.add(new Pair("mbpkg", str));
        arrayList.add(new Pair("rt", com.tencent.mm.plugin.magicbrush.p4.f139357a.b()));
        return arrayList;
    }
}
