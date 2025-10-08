package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public final class FileUnlink {
    static {
        FileUnlink.class.getClassLoader();
        eo.d0.n("appbrandcommon");
    }

    public static native int unlink(String str);

    public static int vfsUnlink(String str) {
        return unlink(w6.i(str, true));
    }
}
