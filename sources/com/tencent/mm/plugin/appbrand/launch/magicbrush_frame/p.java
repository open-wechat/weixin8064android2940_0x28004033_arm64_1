package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final Object a(String str, String str2, String str3, MBFramePkgManagementFsIPCInitArgs mBFramePkgManagementFsIPCInitArgs, WxaPkgWrappingInfo wxaPkgWrappingInfo, Continuation continuation) {
        m2.j("MicroMsg.WAMagicBrushFrameColdLaunchRuntimeLoaderProxy", "registerToMBPkgManagement bizInstance:" + str + ", mbServerProcessName:" + str2 + ", appId:" + str3, null);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        com.tencent.mm.ipcinvoker.f.a(str2, new WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$RegisterToMBPkgManagementDataIPCWrapper(str, str3, mBFramePkgManagementFsIPCInitArgs, wxaPkgWrappingInfo), n.f79438d, new o(rVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }
}
