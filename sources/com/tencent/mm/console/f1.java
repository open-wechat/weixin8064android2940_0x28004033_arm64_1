package com.tencent.mm.console;

import android.content.Intent;
import com.google.protobuf.y6;
import com.tencent.wcdb.Cursor;
import java.io.IOException;

/* loaded from: classes7.dex */
public class f1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.plugin.backup.roambackup.u1 u1Var = com.tencent.mm.plugin.backup.roambackup.u1.f87319a;
            Cursor cursorRawQuery = xu4.f.s(com.tencent.mm.plugin.backup.roambackup.u1.f87325g, false).f427815b.rawQuery("SELECT package_id,package_name,attribute FROM roam_backup_package", null);
            while (cursorRawQuery.moveToNext()) {
                long j16 = cursorRawQuery.getLong(0);
                String string = cursorRawQuery.getString(1);
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "pkgId = " + j16 + ", pkgName = " + string + ", size = " + new com.tencent.wechat.aff.affroam.h().parseFrom(cursorRawQuery.getBlob(2)).f202451d, null);
                } catch (y6 e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "parse attribute error = " + e16.getMessage(), null);
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Shell", e17, "", new Object[0]);
                }
            }
        }
    }
}
