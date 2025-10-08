package com.tencent.mm.plugin.game.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class o1 extends ht4.l0 {

    /* renamed from: d */
    public static final String[] f131956d = {"CREATE INDEX IF NOT EXISTS game_msg_reappear_index ON GameRawMessage ( reappearable,entranceExposure,isRead,isHidden )", "CREATE  INDEX IF NOT EXISTS  game_create_time_index ON GameRawMessage ( createTime ) ", "CREATE  INDEX IF NOT EXISTS  game_red_dot_expire_time_index ON GameRawMessage ( redDotExpireTime ) ", "CREATE  INDEX IF NOT EXISTS  game_expire_time_index ON GameRawMessage ( expireTime ) ", "CREATE  INDEX IF NOT EXISTS  game_show_type_index ON GameRawMessage ( showType ) ", "CREATE  INDEX IF NOT EXISTS  game_game_msg_id_index ON GameRawMessage ( gameMsgId ) ", "CREATE  INDEX IF NOT EXISTS  game_interactive_merge_id_index ON GameRawMessage ( interactiveMergeId ) "};

    /* renamed from: e */
    public static final String[] f131957e = {ht4.l0.getCreateSQLs(e1.W2, "GameRawMessage")};

    public o1(ht4.i0 i0Var) {
        super(i0Var, e1.W2, "GameRawMessage", f131956d);
    }

    public boolean D2(long[] jArr) {
        if (jArr == null || jArr.length == 0) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("msgId in (");
        for (int i16 = 0; i16 < jArr.length; i16++) {
            sb6.append(jArr[i16]);
            if (i16 != jArr.length - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        return execSQL("GameRawMessage", String.format("update GameRawMessage set isRead=1 where %s", sb6.toString()));
    }

    public boolean G0(long[] jArr) {
        if (jArr == null || jArr.length == 0) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("msgId in (");
        for (int i16 = 0; i16 < jArr.length; i16++) {
            sb6.append(jArr[i16]);
            if (i16 != jArr.length - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        return execSQL("GameRawMessage", String.format("delete from GameRawMessage where %s", sb6.toString()));
    }

    public Cursor G1(int i16, int i17, int i18) {
        return rawQuery("select * from GameRawMessage where showType = " + i16 + " and showInMsgList = 1 and isHidden = 0 order by isRead, createTime desc limit " + i17 + ", " + i18, new String[0]);
    }

    public void H2() {
        execSQL("GameRawMessage", "update GameRawMessage set isRead=1 where isRead=0 and " + R0(2, 5, 6, 10, 11, 100) + " and isHidden = 0");
    }

    public LinkedList J1(int i16, int i17, long j16, int i18, int i19) {
        String str;
        String str2;
        String str3;
        if (j16 == 0) {
            str = "9223372036854775807";
        } else {
            str = "" + j16;
        }
        if (i18 == 0) {
            str2 = "(isRead=1 or isRead=0) ";
        } else if (i18 == 1) {
            str2 = "isRead=0 ";
        } else {
            if (i18 != 2) {
                return null;
            }
            str2 = "isRead=1 ";
        }
        if (i16 != 65536) {
            str3 = "msgType=" + i16 + " and ";
        } else {
            str3 = "";
        }
        if (i17 != -1) {
            str3 = "reportType=" + i17 + " and ";
        }
        String str4 = String.format("select * from GameRawMessage where " + str3 + "msgId<%s and " + str2 + "order by createTime desc limit %s", str, "" + i19);
        LinkedList linkedList = new LinkedList();
        Cursor cursorRawQuery = rawQuery(str4, new String[0]);
        if (cursorRawQuery == null) {
            return linkedList;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                e1 e1Var = new e1();
                e1Var.convertFrom(cursorRawQuery);
                linkedList.add(e1Var);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return linkedList;
    }

    public void J2(int i16) {
        execSQL("GameRawMessage", "update GameRawMessage set isRead=1 where showType=" + i16);
    }

    public e1 K1(e1 e1Var) {
        String str = "select * from GameRawMessage where redDotExpireTime>" + x8.i1() + " and isRead=0 and isHidden=0 order by redDotExpireTime desc";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "getTabRedDotMsg sql:%s", str);
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        e1 e1Var2 = null;
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                e1Var2 = new e1();
                e1Var2.convertFrom(cursorRawQuery);
                if (e1Var == null || e1Var2.field_msgId != e1Var.field_msgId) {
                    break;
                }
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return e1Var2;
    }

    public e1 M1(String str) {
        String str2 = "select * from GameRawMessage where redDotExpireTime>" + x8.i1() + " and isRead=0 and isHidden=0 order by redDotExpireTime desc";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "getTabRedDotMsg sql:%s", str2);
        Cursor cursorRawQuery = rawQuery(str2, new String[0]);
        e1 e1Var = null;
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                e1Var = new e1();
                e1Var.convertFrom(cursorRawQuery);
                if (x8.K0(str) || e1Var.field_gameMsgId.equals(str)) {
                    break;
                }
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return e1Var;
    }

    public boolean O0(int i16) {
        return execSQL("GameRawMessage", "delete from GameRawMessage where showType = " + i16);
    }

    public final String R0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return "1=1";
        }
        String str = "(";
        for (int i16 = 0; i16 < iArr.length - 1; i16++) {
            str = str + "msgType=" + iArr[i16] + " or ";
        }
        return (str + "msgType=" + iArr[iArr.length - 1]) + ")";
    }

    public e1 S0(long j16) {
        e1 e1Var = new e1();
        e1Var.field_msgId = j16;
        if (get(e1Var, new String[0])) {
            return e1Var;
        }
        return null;
    }

    public int X1(int i16) {
        Cursor cursorRawQuery = rawQuery("select sum(hasMergedCount) from GameRawMessage where showType = " + i16 + " and isRead=0 and showInMsgList = 1 and isHidden = 0", new String[0]);
        if (cursorRawQuery == null) {
            return 0;
        }
        int i17 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i17;
    }

    public List c2() {
        Cursor cursorRawQuery = rawQuery("select * from GameRawMessage where isRead=0 and isHidden=0 and expireTime>" + x8.i1() + " and channel=2 and entranceExposure=0 order by createTime desc limit 36", new String[0]);
        ArrayList arrayList = new ArrayList();
        if (cursorRawQuery == null) {
            return arrayList;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                e1 e1Var = new e1();
                e1Var.convertFrom(cursorRawQuery);
                arrayList.add(e1Var);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public int d1(int i16) {
        String str;
        if (i16 != 65536) {
            str = "select count(msgId) from GameRawMessage where showType = " + i16;
        } else {
            str = "select count(msgId) from GameRawMessage";
        }
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            return 0;
        }
        int i17 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i17;
    }

    public e1 e1(int i16) {
        Cursor cursorRawQuery = rawQuery("select * from GameRawMessage where showType = " + i16 + " and isRead=0 and showInMsgList = 1 and isHidden = 0 order by isRead, createTime desc", new String[0]);
        e1 e1Var = null;
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            e1Var = new e1();
            e1Var.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return e1Var;
    }

    public e1 g1(String str) {
        Cursor cursorRawQuery = rawQuery("select * from GameRawMessage where gameMsgId = \"" + str + "\"", new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        e1 e1Var = new e1();
        if (cursorRawQuery.moveToFirst()) {
            e1Var.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return e1Var;
    }

    public void i2() {
        int[] iArr = {10000, 100, 100};
        for (int i16 = 0; i16 < 3; i16++) {
            Cursor cursorRawQuery = rawQuery("select * from GameRawMessage where showType= " + i16 + " limit 1", new String[0]);
            if (cursorRawQuery == null) {
                return;
            }
            if (cursorRawQuery.moveToFirst()) {
                e1 e1Var = new e1();
                e1Var.convertFrom(cursorRawQuery);
                for (int i17 = 0; i17 < iArr[i16]; i17++) {
                    e1Var.systemRowid = System.currentTimeMillis();
                    e1Var.field_msgId = System.currentTimeMillis();
                    insert(e1Var);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "insert success", null);
            }
            cursorRawQuery.close();
        }
    }

    public int m1() {
        Cursor cursorRawQuery = rawQuery("select count(*) from GameRawMessage where " + R0(2, 5, 6, 10, 11, 100) + " and isRead=0 and showInMsgList = 1 and isHidden = 0", new String[0]);
        if (cursorRawQuery == null) {
            return 0;
        }
        int i16 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        return i16;
    }

    public void o2(String str) {
        if (x8.K0(str)) {
            return;
        }
        e1 e1VarG1 = g1(str);
        if (e1VarG1 != null) {
            e1VarG1.field_redDotExpireTime = 0L;
            update(e1VarG1, new String[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "removeTabRedDot gameMsgId:%s", str);
    }

    public int r1(int i16) {
        Cursor cursorV1 = v1(i16);
        if (cursorV1 == null) {
            return 0;
        }
        int i17 = cursorV1.moveToFirst() ? cursorV1.getInt(0) : 0;
        cursorV1.close();
        return i17;
    }

    public Cursor v1(int i16) {
        return rawQuery("select * from GameRawMessage where showType = " + i16 + " and showInMsgList = 1 and isHidden = 0 order by isRead, createTime desc", new String[0]);
    }

    public boolean v2(long j16) {
        return execSQL("GameRawMessage", "update GameRawMessage set entranceExposure=1 where msgId=" + j16);
    }

    public void x0(int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "delMessageByMsgTypeAndTimeStamp  ret:%s", Boolean.valueOf(execSQL("GameRawMessage", "delete from GameRawMessage where msgId < (" + j16 + ") and showType = " + i16)));
    }
}
