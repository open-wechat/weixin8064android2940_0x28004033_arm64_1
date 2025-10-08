package com.tencent.mm.plugin.finder.assist;

import java.io.File;

/* loaded from: classes8.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final s2 f97058d = new s2();

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strE = rg0.j1.u().e();
        kotlin.jvm.internal.o.f(strE, "getExternalAccountPath(...)");
        String strR = wk5.i0.r(strE, "MicroMsg", "cache", false);
        String strE2 = rg0.j1.u().e();
        String strConcat = strR.concat("finder/video/");
        String str = strE2 + "finder/video/";
        boolean zE = ai5.q.e(new File(strConcat));
        boolean zE2 = ai5.q.e(new File(str));
        boolean zE3 = ai5.q.e(new File(strR.concat("finder/image/")));
        boolean zE4 = ai5.q.e(new File(strE2 + "finder/image/"));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_CLEAN_OLD_FINDER_MEDIA_BOOLEAN, Boolean.FALSE);
        v2 v2Var = v2.f97121a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFolderClearManager", "[checkClear] clear old finder media dir. oldFinderVideoPath=" + strConcat + " oldBeforeVFSFinderVideoPath=" + str + " ret=(" + zE + ':' + zE2 + '-' + zE3 + ':' + zE4 + ") Cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
    }
}
