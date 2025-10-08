package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import nt0.s7;

/* loaded from: classes4.dex */
public final class p extends s7 {
    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrandCollectionRecordTableUpgradeIssueDataTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COLLECTION_RECORD_TABLE_UPGRADE_ISSUE_DONE_BOOLEAN, false);
    }

    @Override // nt0.s7
    public void c(int i16) {
        try {
            h9.sa().i("AppBrandStarApp", "update AppBrandStarApp set orderSequence = updateTime");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COLLECTION_RECORD_TABLE_UPGRADE_ISSUE_DONE_BOOLEAN, Boolean.TRUE);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandCollectionRecordTableUpgradeIssueDataTransfer", th6, "transfer failed", new Object[0]);
        }
    }
}
