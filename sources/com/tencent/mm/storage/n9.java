package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n9 extends ht4.l0 implements s53.k0 {

    /* renamed from: e */
    public static final String[] f183651e = {ht4.l0.getCreateSQLs(m9.H, "shakeverifymessage")};

    /* renamed from: f */
    public static final String[] f183652f = {"CREATE INDEX IF NOT EXISTS  shakeverifymessage_unread_index ON shakeverifymessage ( status )", "CREATE INDEX IF NOT EXISTS shakeverifymessage_statusIndex ON shakeverifymessage ( status )", "CREATE INDEX IF NOT EXISTS shakeverifymessage_createtimeIndex ON shakeverifymessage ( createtime )"};

    /* renamed from: d */
    public final ht4.i0 f183653d;

    public n9(ht4.i0 i0Var) {
        super(i0Var, m9.H, "shakeverifymessage", f183652f);
        this.f183653d = i0Var;
    }

    public m9 G0() {
        Cursor cursorA = this.f183653d.a("SELECT * FROM " + getTableName() + " ORDER BY createtime DESC LIMIT 1", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        m9 m9Var = new m9();
        m9Var.convertFrom(cursorA);
        cursorA.close();
        return m9Var;
    }

    public m9[] O0(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShakeVerifyMessageStorage", "getLastRecvShakeMsg fail, talker is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("select * from ShakeVerifyMessage where isSend = 0 and sayhiuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createTime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183653d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            m9 m9Var = new m9();
            m9Var.convertFrom(cursorA);
            arrayList.add(m9Var);
        }
        cursorA.close();
        if (arrayList.size() == 0) {
            return null;
        }
        return (m9[]) arrayList.toArray(new m9[arrayList.size()]);
    }

    public m9[] R0(String str, int i16) {
        StringBuilder sb6 = new StringBuilder("select *, rowid from ShakeVerifyMessage  where sayhiuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createtime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183653d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            m9 m9Var = new m9();
            m9Var.convertFrom(cursorA);
            arrayList.add(m9Var);
        }
        cursorA.close();
        if (arrayList.size() == 0) {
            return null;
        }
        return (m9[]) arrayList.toArray(new m9[arrayList.size()]);
    }

    public int S0() {
        Cursor cursorA = this.f183653d.a("select count(*) from " + getTableName() + " where status != 4", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0;
        }
        int i16 = cursorA.getInt(0);
        cursorA.close();
        if (i16 > 0) {
            return i16;
        }
        return 0;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: d1 */
    public boolean insert(m9 m9Var) {
        if (m9Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShakeVerifyMessageStorage", "insert fail, shakeMsg is null", null);
            return false;
        }
        if (!super.insert(m9Var)) {
            return false;
        }
        doNotify(m9Var.systemRowid + "");
        return true;
    }

    @Override // ht4.l0
    public int getCount() {
        Cursor cursorA = this.f183653d.a("select count(*) from " + getTableName(), null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0;
        }
        int i16 = cursorA.getInt(0);
        cursorA.close();
        if (i16 > 0) {
            return i16;
        }
        return 0;
    }

    public void x0(String str) {
        int iDelete = this.f183653d.delete(getTableName(), "svrid = '" + str + "'", null);
        if (iDelete > 0) {
            doNotify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShakeVerifyMessageStorage", "delBySvrId = " + iDelete, null);
    }
}
