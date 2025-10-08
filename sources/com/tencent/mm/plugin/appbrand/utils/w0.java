package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class w0 {
    public w0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String str, int i16) {
        Boolean boolFa = ((j20.u) ((j20.x) bv4.n0.c(j20.x.class))).fa(str, i16);
        kotlin.jvm.internal.o.f(boolFa, "isGameLiving(...)");
        if (boolFa.booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandVoipHelper", "canJoinVOIP: is game living", null);
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48156g11);
        }
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, g1.class);
        if (iPCString != null) {
            return iPCString.f64406d;
        }
        return null;
    }
}
