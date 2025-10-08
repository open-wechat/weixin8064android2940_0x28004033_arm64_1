package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes6.dex */
public final class y8 {

    /* renamed from: a, reason: collision with root package name */
    public static final y8 f85122a = new y8();

    public final void a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        String str3 = str2 == null ? "null" : str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIEnterAnimationCompleteIPCNotify", "doNotify current:" + com.tencent.mm.app.z.f51272c + ", target:" + str + ", activity:" + str2, null);
        com.tencent.mm.ipcinvoker.extension.l.a(str, new IPCString(str3), x8.class, null);
    }
}
