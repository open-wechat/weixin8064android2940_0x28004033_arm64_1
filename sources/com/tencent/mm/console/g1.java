package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes7.dex */
public class g1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            try {
                String stringExtra = intent.getStringExtra("packageId");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageId = " + stringExtra, null);
                com.tencent.wechat.aff.affroam.o0 o0VarH = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().h(Long.parseLong(stringExtra));
                if (o0VarH != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageInfo.getFirstBackupStartTime = " + o0VarH.f202522f, null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageInfo.getLastBackupStopOrErrorTime = " + o0VarH.f202521e, null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageInfo.getIsDeleted = " + o0VarH.f202524h, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageInfo is null", null);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "packageInfo error = " + th6.getMessage(), null);
            }
        }
    }
}
