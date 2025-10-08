package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class FileStat {
    static {
        FileStat.class.getClassLoader();
        eo.d0.n("appbrandcommon");
    }

    public static native int stat(String str, FileStructStat fileStructStat);

    public static int vfsStat(String str, FileStructStat fileStructStat) {
        return stat(w6.i(str, false), fileStructStat);
    }
}
