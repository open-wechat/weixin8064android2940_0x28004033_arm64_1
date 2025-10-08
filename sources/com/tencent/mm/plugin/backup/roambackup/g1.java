package com.tencent.mm.plugin.backup.roambackup;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import nt0.n8;

/* loaded from: classes7.dex */
public final /* synthetic */ class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final g1 f87191d = new g1();

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4Var = dg1.c.f211102d;
        m2.j("MicroMsg.BackupMsgLogic", "cleanWild, mmkv.count = %d", Long.valueOf(r4Var.g()));
        dg1.c.f211099a = true;
        for (String str : r4Var.b()) {
            m2.j("MicroMsg.BackupMsgLogic", "getRoamBackupMMKV, key = %s, val = %s", str, r4Var.s(str));
            Cursor cursorK = ((k8) n8.b().v()).f183579r.k(StateEvent.Name.MESSAGE, null, "msgSvrId=?", new String[]{"" + Long.valueOf(str).longValue()}, null, null, null, 2);
            boolean z16 = cursorK.getCount() > 0;
            cursorK.close();
            m2.j("MicroMsg.BackupMsgLogic", "getRoamBackupMMKV, key = %s, hasMsgInfo = %s", str, Boolean.valueOf(z16));
            if (!z16) {
                for (String str2 : r4Var.s(str).split(";")) {
                    if (!str2.isEmpty()) {
                        m2.j("MicroMsg.BackupMsgLogic", "getRoamBackupMMKV wild file = %s, delRet = %s", str2, Boolean.valueOf(w6.h(str2)));
                    }
                }
            }
        }
        dg1.c.f211099a = false;
        m2.j("MicroMsg.BackupMsgLogic", "cleanWild completed", null);
        r4Var.d();
        r4.I("BackupMsgLogic", 1, null).d();
    }
}
