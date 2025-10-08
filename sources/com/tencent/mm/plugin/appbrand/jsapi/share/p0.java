package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes6.dex */
public final class p0 {
    public p0(kotlin.jvm.internal.i iVar) {
    }

    public final int a(String str) {
        if (kotlin.jvm.internal.o.b(str, ShareConstants.DEXMODE_RAW)) {
            return 1;
        }
        if (kotlin.jvm.internal.o.b(str, "compressed")) {
            return 0;
        }
        return a("compressed");
    }
}
