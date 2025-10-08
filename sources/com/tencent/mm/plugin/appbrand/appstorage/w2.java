package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class w2 extends h3 {
    public w2(i3 i3Var) {
        super(i3Var, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.h3
    public i1 b(r6 r6Var) {
        return r6Var.m() ? i1.OK : i1.RET_NOT_EXISTS;
    }
}
