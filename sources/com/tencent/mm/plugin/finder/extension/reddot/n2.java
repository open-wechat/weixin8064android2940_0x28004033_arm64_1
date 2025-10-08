package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.lk2;

/* loaded from: classes2.dex */
public final class n2 implements pp2.x8 {
    @Override // pp2.x8
    public boolean a(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        ra raVar = new ra();
        raVar.y0(ctrInfo);
        if (!raVar.l1()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", "LongVideoReddot before save1 " + raVar + '}', null);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LONG_VIDEO_REDOT_INFO_STRING_SYNC;
        byte[] byteArray = ctrInfo.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        r2VarD.x(y2Var, new String(byteArray, wk5.c.f393262c));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }
}
