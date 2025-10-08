package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;

/* loaded from: classes8.dex */
public class v2 implements g3 {
    public v2(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        zc1.e0 e0Var = (zc1.e0) objArr[0];
        boolean zM = r6Var.m();
        i1 i1Var = i1.RET_NOT_EXISTS;
        if (!zM) {
            return i1Var;
        }
        if (!r6Var.x()) {
            return i1.ERR_PERMISSION_DENIED;
        }
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        try {
            e0Var.f443487a = w6.D(r6Var);
            return i1.OK;
        } catch (FileNotFoundException unused) {
            return i1Var;
        }
    }
}
