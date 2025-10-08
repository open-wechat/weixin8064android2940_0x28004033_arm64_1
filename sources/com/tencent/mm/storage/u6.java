package com.tencent.mm.storage;

import android.database.Cursor;
import com.tencent.mm.repairer.config.friend.RepairerConfigShowCheckBoxDeleteContact;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class u6 extends ht4.l0 implements s53.r {

    /* renamed from: f */
    public static final String[] f183815f = {ht4.l0.getCreateSQLs(t6.H, "fmessage_msginfo")};

    /* renamed from: g */
    public static final String[] f183816g = {"CREATE INDEX IF NOT EXISTS  fmessageTalkerIndex ON fmessage_msginfo ( talker )"};

    /* renamed from: d */
    public final ht4.i0 f183817d;

    /* renamed from: e */
    public final v6 f183818e;

    public u6(ht4.i0 i0Var) {
        super(i0Var, t6.H, "fmessage_msginfo", f183816g);
        this.f183817d = i0Var;
        this.f183818e = new v6(this, i0Var);
    }

    public boolean G0(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FMessageMsgInfoStorage", "deleteByTalker fail, talker is null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("delete from fmessage_msginfo where talker = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        String string = sb6.toString();
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.sdk.platformtools.c4.b(true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageMsgInfoStorage", "deleteByTalker() called with: talker = [" + str + "]", null);
        }
        return this.f183817d.i("fmessage_msginfo", string);
    }

    public List O0(int i16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f183817d.a("select *, rowid from fmessage_msginfo where type = " + i16, null, 2);
        while (cursorA.moveToNext()) {
            t6 t6Var = new t6();
            t6Var.convertFrom(cursorA);
            arrayList.add(t6Var);
        }
        cursorA.close();
        arrayList.size();
        return arrayList;
    }

    public t6[] R0(String str, int i16) {
        StringBuilder sb6 = new StringBuilder("select *, rowid from fmessage_msginfo  where talker = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createTime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183817d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            t6 t6Var = new t6();
            t6Var.convertFrom(cursorA);
            arrayList.add(t6Var);
        }
        cursorA.close();
        return (t6[]) arrayList.toArray(new t6[arrayList.size()]);
    }

    public t6 S0(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FMessageMsgInfoStorage", "getLastFMsg fail, talker is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("select * from fmessage_msginfo where talker = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createTime DESC limit 1");
        Cursor cursorA = this.f183817d.a(sb6.toString(), null, 2);
        t6 t6Var = new t6();
        if (cursorA.moveToFirst()) {
            t6Var.convertFrom(cursorA);
        }
        cursorA.close();
        return t6Var;
    }

    public t6 d1(String str) {
        t6[] t6VarArrE1 = e1(str, 1);
        if (t6VarArrE1 == null || t6VarArrE1.length <= 0) {
            return null;
        }
        return t6VarArrE1[0];
    }

    public t6[] e1(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FMessageMsgInfoStorage", "getLastRecvFMsg fail, talker is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("select * from fmessage_msginfo where isSend != 1 and talker = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("' order by createTime DESC limit ");
        sb6.append(i16);
        Cursor cursorA = this.f183817d.a(sb6.toString(), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            t6 t6Var = new t6();
            t6Var.convertFrom(cursorA);
            arrayList.add(t6Var);
        }
        cursorA.close();
        return (t6[]) arrayList.toArray(new t6[arrayList.size()]);
    }

    public t6 g1(d3 d3Var) {
        v6 v6Var = this.f183818e;
        v6Var.getClass();
        if (d3Var == null) {
            return null;
        }
        String strH1 = d3Var.h1();
        String strQ0 = d3Var.Q0();
        t6 t6VarB = v6Var.b(strH1);
        return t6VarB == null ? v6Var.b(strQ0) : t6VarB;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: m1 */
    public boolean insert(t6 t6Var) {
        if (t6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FMessageMsgInfoStorage", "insert fail, fmsgInfo is null", null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            t6Var.toJSON().toString();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        if (!super.insert(t6Var)) {
            return false;
        }
        doNotify(t6Var.systemRowid + "");
        return true;
    }

    public void x0(t6 insertMsgInfo) {
        v6 v6Var = this.f183818e;
        v6Var.getClass();
        kotlin.jvm.internal.o.g(insertMsgInfo, "insertMsgInfo");
        boolean z16 = qy1.d.g().c(new RepairerConfigShowCheckBoxDeleteContact()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageMsgInfoStorage", "beforeInsertVerify insertMsgInfo type:" + insertMsgInfo.field_type + " isSender:" + insertMsgInfo.field_isSend + " isShowCheckBoxDeleteContact:" + z16, null);
        if (insertMsgInfo.field_type == 1 && z16) {
            String str = insertMsgInfo.field_talker;
            String str2 = insertMsgInfo.field_encryptTalker;
            t6 t6VarB = v6Var.b(str);
            if (t6VarB != null && t6VarB.field_isContactDeleted == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FMessageMsgInfoStorage", "beforeInsertVerify need delete old fMsgInfos talker:" + str + " enTalker:" + str2, null);
                if (str == null || wk5.n0.K(str)) {
                    return;
                }
                v6Var.f183840a.G0(str);
            }
        }
    }
}
