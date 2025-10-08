package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class c {
    public static void a(String str) {
        m2.j("MicroMsg.AppBrand.AppBrandCheckOnlineStatusTask", "invoke appId:%s", str);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(""), b.class, new a(str));
    }
}
