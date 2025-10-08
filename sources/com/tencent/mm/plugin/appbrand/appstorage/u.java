package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public class u implements t6 {
    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return r6Var.m() && !r6Var.w() && !x8.K0(r6Var.getName()) && r6Var.getName().startsWith("store_");
    }
}
