package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes4.dex */
public class o extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183654e = {ht4.l0.getCreateSQLs(n.f183623p, "BackupRecoverMsgListDataId")};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f183655d;

    public o(xu4.a0 a0Var) {
        super(a0Var, n.f183623p, "BackupRecoverMsgListDataId", null);
        this.f183655d = a0Var;
    }

    public boolean G0() {
        Cursor cursorA = this.f183655d.a("SELECT * FROM BackupRecoverMsgListDataId", null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupRecoverMsgListDataIdStorage", "isMsgListDataIdExist failed.", null);
            return false;
        }
        if (cursorA.getCount() > 0) {
            cursorA.close();
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupRecoverMsgListDataIdStorage", "No data in BackupRecoverMsgListDataIdStorage.", null);
        cursorA.close();
        return false;
    }

    @Override // ht4.l0
    public boolean update(long j16, ht4.f0 f0Var) {
        return super.update(j16, (n) f0Var);
    }

    public String x0(String str) {
        Cursor cursorA = this.f183655d.a("SELECT * FROM BackupRecoverMsgListDataId WHERE msgListDataId = \"" + str + "\" ", null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupRecoverMsgListDataIdStorage", "getSessionNameByMsgListDataId failed, msgListDataId:%s", str);
            return null;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        n nVar = new n();
        nVar.convertFrom(cursorA);
        cursorA.close();
        return nVar.field_sessionName;
    }
}
