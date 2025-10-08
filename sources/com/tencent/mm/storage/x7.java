package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x7 extends ht4.l0 implements s53.u {

    /* renamed from: e */
    public static final String[] f183895e = {ht4.l0.getCreateSQLs(w7.N, "LBSVerifyMessage")};

    /* renamed from: d */
    public final ht4.i0 f183896d;

    public x7(ht4.i0 i0Var) {
        super(i0Var, w7.N, "LBSVerifyMessage", gl.z6.f253983v);
        this.f183896d = i0Var;
    }

    public void G0(String str) {
        int iDelete = this.f183896d.delete(getTableName(), "sayhiuser = '" + str + "' or sayhiencryptuser='" + str + "'", null);
        if (iDelete > 0) {
            doNotify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LBSVerifyMessageStorage", "delByUserName = " + iDelete, null);
    }

    public w7 O0(String str, int i16) {
        StringBuilder sb6 = new StringBuilder("select *, rowid from LBSVerifyMessage  where (sayhiuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' or sayhiencryptuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("') and flag=");
        sb6.append(i16);
        sb6.append(" order by createtime DESC limit 1");
        w7 w7Var = null;
        Cursor cursorA = this.f183896d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            w7Var = new w7();
            w7Var.convertFrom(cursorA);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LBSVerifyMessageStorage", "getLBSVerifyMessage, cursor count = 0", null);
        }
        cursorA.close();
        return w7Var;
    }

    public w7[] R0(String str, int i16) {
        StringBuilder sb6 = new StringBuilder("select *, rowid from LBSVerifyMessage  where sayhiuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' or sayhiencryptuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createtime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183896d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            w7 w7Var = new w7();
            w7Var.convertFrom(cursorA);
            arrayList.add(w7Var);
        }
        cursorA.close();
        return (w7[]) arrayList.toArray(new w7[arrayList.size()]);
    }

    public w7[] S0(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LBSVerifyMessageStorage", "getLastRecvLbsMsg fail, talker is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("select * from LBSVerifyMessage where isSend = 0 and (sayhiuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' or sayhiencryptuser = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("') order by createTime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183896d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            w7 w7Var = new w7();
            w7Var.convertFrom(cursorA);
            arrayList.add(w7Var);
        }
        cursorA.close();
        return (w7[]) arrayList.toArray(new w7[arrayList.size()]);
    }

    public w7 d1() {
        Cursor cursorA = this.f183896d.a("SELECT * FROM " + getTableName() + " where status != 4 ORDER BY createtime DESC LIMIT 1", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        w7 w7Var = new w7();
        w7Var.convertFrom(cursorA);
        cursorA.close();
        return w7Var;
    }

    public int e1() {
        Cursor cursorA = this.f183896d.a("select count(*) from " + getTableName() + " where status != 4", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return 0;
        }
        int i16 = cursorA.getInt(0);
        cursorA.close();
        return i16;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: g1 */
    public boolean insert(w7 w7Var) {
        if (w7Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LBSVerifyMessageStorage", "insert fail, lbsMsg is null", null);
            return false;
        }
        if (!super.insert(w7Var)) {
            return false;
        }
        doNotify(w7Var.systemRowid + "");
        return true;
    }

    @Override // ht4.l0
    public int getCount() {
        Cursor cursorA = this.f183896d.a("select count(*) from " + getTableName(), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public void x0(String str) {
        int iDelete = this.f183896d.delete(getTableName(), "svrid = '" + str + "'", null);
        if (iDelete > 0) {
            doNotify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LBSVerifyMessageStorage", "delBySvrId = " + iDelete, null);
    }
}
