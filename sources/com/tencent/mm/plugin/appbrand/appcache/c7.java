package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class c7 {

    /* renamed from: a */
    public static final n7 f71098a = new n7();

    public static void a() {
        ICommLibReader wxaCommLibRuntimeReader$PkgReader;
        Object objInvoke = f71098a.invoke(IPCVoid.f64407d);
        if (objInvoke instanceof ICommLibReader) {
            wxaCommLibRuntimeReader$PkgReader = (ICommLibReader) objInvoke;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "doNotify check ok ret[%s]", objInvoke);
        } else if (objInvoke instanceof WxaPkgWrappingInfo) {
            WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) objInvoke;
            wxaCommLibRuntimeReader$PkgReader = wxaPkgWrappingInfo.f71038f ? AssetReader.f71010m : new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfo);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "doNotify check ok ret[%s]", objInvoke);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "doNotify check failed ret[%s]", objInvoke);
            wxaCommLibRuntimeReader$PkgReader = AssetReader.f71010m;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "doNotify invoke ipc reset with reader:%s", wxaCommLibRuntimeReader$PkgReader);
        Objects.requireNonNull(wxaCommLibRuntimeReader$PkgReader);
        String[] strArr = rg0.j1.f345510l;
        for (int i16 = 0; i16 < 5; i16++) {
            String str = com.tencent.mm.sdk.platformtools.a3.f181961b + strArr[i16];
            if (com.tencent.mm.sdk.platformtools.a3.r(str)) {
                com.tencent.mm.ipcinvoker.extension.l.a(str, wxaCommLibRuntimeReader$PkgReader, a7.class, null);
            }
        }
        if (p7.f71324a != null) {
            new a7().invoke(wxaCommLibRuntimeReader$PkgReader, null);
        }
    }

    public static void b(int i16) {
        a();
    }

    public static void c() {
        try {
            f71098a.invoke(IPCVoid.f64407d);
        } catch (WxaCommLibRuntimeReader$AccountNotReadyError unused) {
            throw new nt0.c();
        }
    }
}
