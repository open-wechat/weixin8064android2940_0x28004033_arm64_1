package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class f3 extends h3 {
    public f3(i3 i3Var) {
        super(i3Var, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.h3
    public i1 b(r6 r6Var) {
        if (r6Var.w()) {
            return i1.ERR_IS_DIRECTORY;
        }
        if (!r6Var.m()) {
            return i1.RET_NOT_EXISTS;
        }
        int iVfsUnlink = FileUnlink.vfsUnlink(r6Var.t());
        if (iVfsUnlink != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "unlink err %d, %s", Integer.valueOf(iVfsUnlink), r6Var.t());
        }
        return iVfsUnlink == 0 ? i1.OK : i1.ERR_OP_FAIL;
    }
}
