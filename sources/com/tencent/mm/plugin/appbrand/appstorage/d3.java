package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class d3 implements g3 {
    public d3(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        long jLongValue;
        String str;
        long j16;
        zc1.e0 e0Var = (zc1.e0) objArr[0];
        if (objArr.length >= 4) {
            String str2 = (String) objArr[1];
            long jLongValue2 = ((Long) objArr[2]).longValue();
            jLongValue = ((Long) objArr[3]).longValue();
            j16 = jLongValue2;
            str = str2;
        } else {
            jLongValue = Long.MAX_VALUE;
            str = null;
            j16 = 0;
        }
        return !r6Var.m() ? i1.RET_NOT_EXISTS : !r6Var.x() ? i1.ERR_PERMISSION_DENIED : k1.a(r6Var) ? i1.ERR_SYMLINK : e0Var != null ? k1.e(r6Var.o(), e0Var, str, j16, jLongValue) : i1.OK;
    }
}
