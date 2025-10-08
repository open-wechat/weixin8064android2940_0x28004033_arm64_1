package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class y2 implements g3 {
    public y2(i3 i3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        return r6Var.m() ? i1.RET_ALREADY_EXISTS : (!((Boolean) objArr[0]).booleanValue() ? r6Var.H() : r6Var.H()) ? i1.ERR_OP_FAIL : i1.OK;
    }
}
