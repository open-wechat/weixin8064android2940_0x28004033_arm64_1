package com.tencent.mm.plugin.magicbrush;

import java.util.HashSet;

/* loaded from: classes8.dex */
public abstract class n4 {
    public static final MBBuildConfig a(MBBuildConfig mBBuildConfig, HashSet clsNames) {
        kotlin.jvm.internal.o.g(mBBuildConfig, "<this>");
        kotlin.jvm.internal.o.g(clsNames, "clsNames");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        mBBuildConfig.f139128e.addAll(clsNames);
        return mBBuildConfig;
    }
}
