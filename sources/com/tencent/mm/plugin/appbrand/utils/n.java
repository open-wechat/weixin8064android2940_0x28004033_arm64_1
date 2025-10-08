package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;

/* loaded from: classes8.dex */
public final class n implements o2 {
    public n(kotlin.jvm.internal.i iVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.o2
    public p2 a(com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        Context context;
        if (tVar == null || (context = tVar.getContext()) == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        return new o(context);
    }
}
