package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class o2 implements g3 {
    public o2(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        if (!r6Var.m()) {
            return i1.RET_NOT_EXISTS;
        }
        int iVfsStat = FileStat.vfsStat(r6Var.t(), (FileStructStat) objArr[0]);
        if (iVfsStat != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "stat err %d, %s", Integer.valueOf(iVfsStat), r6Var.t());
        }
        return iVfsStat == 0 ? i1.OK : i1.ERR_OP_FAIL;
    }
}
