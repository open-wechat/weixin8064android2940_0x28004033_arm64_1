package com.tencent.mm.plugin.appbrand.appusage;

import nt0.s7;

/* loaded from: classes.dex */
public final class r3 extends s7 {
    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrand.DuplicateUsageUsernameSetFlagDataTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return (i16 != 0) & (i16 < 637927936);
    }

    @Override // nt0.s7
    public void c(int i16) {
        if (b(i16)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.APPBRAND_PREDOWNLOAD_DONE_USAGE_USERNAME_DUPLICATE_BEFORE_BOOLEAN_SYNC, Boolean.FALSE);
        }
    }
}
