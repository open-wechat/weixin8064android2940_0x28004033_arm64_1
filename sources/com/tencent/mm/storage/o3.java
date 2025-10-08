package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MergeCursor;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o3 extends ht4.y0 implements h7 {

    /* renamed from: j */
    public static final String[] f183658j;

    /* renamed from: k */
    public static final String[] f183659k;

    /* renamed from: l */
    public static final String f183660l;

    /* renamed from: m */
    public static final String f183661m;

    /* renamed from: d */
    public final ht4.i0 f183662d;

    /* renamed from: e */
    public int f183663e = 0;

    /* renamed from: f */
    public Map f183664f = null;

    /* renamed from: g */
    public final rj.j f183665g = new mn0.i(200);

    /* renamed from: h */
    public final rj.j f183666h = new mn0.i(400);

    /* renamed from: i */
    public final n3 f183667i = new n3(null);

    static {
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        f183658j = new String[]{ht4.l0.getCreateSQLs(e0Var, "rcontact"), ht4.l0.getCreateSQLs(e0Var, "bottlecontact"), ht4.l0.getCreateSQLs(e3.f183339p, "ContactCmdBuf"), "CREATE TABLE IF NOT EXISTS contact ( contactID INTEGER PRIMARY KEY, sex INT, type INT, showHead INT, username VARCHAR(40), nickname VARCHAR(40), pyInitial VARCHAR(40), quanPin VARCHAR(60), reserved TEXT );", "CREATE TABLE IF NOT EXISTS contact_ext ( username VARCHAR(40), Uin INTEGER DEFAULT 0, Email VARCHAR(128), Mobile VARCHAR(40), ShowFlag INTEGER DEFAULT 0 , ConType INTEGER DEFAULT 0 , ConRemark TEXT, ConRemark_PYShort TEXT, ConRemark_PYFull TEXT, ConQQMBlog TEXT, ConSMBlog TEXT, DomainList TEXT, reserved1 INT DEFAULT 0 , reserved2 INT DEFAULT 0 , reserved3 INT DEFAULT 0 , reserved4 INT DEFAULT 0 , reserved5 INT DEFAULT 0 , reserved6 TEXT, reserved7 TEXT, reserved8 TEXT, reserved9 TEXT, reserved10 TEXT, weiboflag  INT DEFAULT 0 ,weibonickname TEXT  );"};
        f183659k = new String[]{"CREATE UNIQUE INDEX IF NOT EXISTS  contact_username_unique_index ON rcontact ( username )", "CREATE INDEX IF NOT EXISTS  contact_alias_index ON rcontact ( alias )", "CREATE INDEX IF NOT EXISTS  en_username_unique_index ON rcontact ( encryptUsername )", "CREATE UNIQUE INDEX IF NOT EXISTS  bottle_username_unique_index ON bottlecontact ( username )", "CREATE INDEX IF NOT EXISTS type_verifyFlag_index ON rcontact ( type,verifyFlag ) ", "CREATE INDEX IF NOT EXISTS contact_usernameflag_index ON rcontact ( usernameFlag ) "};
        f183660l = "showHead = 32";
        f183661m = "type & 64 !=0  AND type >= 64";
    }

    public o3(xu4.a0 a0Var) {
        boolean z16;
        Cursor cursorA = a0Var.a("PRAGMA table_info( contact_ext )", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z17 = false;
        boolean z18 = false;
        while (true) {
            z16 = true;
            if (!cursorA.moveToNext() || (z17 && z18)) {
                break;
            }
            if (columnIndex >= 0) {
                String string = cursorA.getString(columnIndex);
                if ("weiboNickname".equalsIgnoreCase(string)) {
                    z18 = true;
                } else if ("weiboFlag".equalsIgnoreCase(string)) {
                    z17 = true;
                }
            }
        }
        cursorA.close();
        if (!z17) {
            a0Var.i("contact_ext", "Alter table contact_ext add weiboFlag INT DEFAULT 0 ");
        }
        if (!z18) {
            a0Var.i("contact_ext", "Alter table contact_ext add weiboNickname INT DEFAULT 0 ");
        }
        Cursor cursorA2 = a0Var.a("PRAGMA table_info( rcontact )", null, 2);
        int columnIndex2 = cursorA2.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        while (true) {
            if (cursorA2.moveToNext()) {
                if (columnIndex2 >= 0 && "verifyFlag".equalsIgnoreCase(cursorA2.getString(columnIndex2))) {
                    break;
                }
            } else {
                z16 = false;
                break;
            }
        }
        cursorA2.close();
        if (!z16) {
            a0Var.i("rcontact", "Alter table rcontact add verifyFlag INT DEFAULT 0 ");
        }
        Iterator<String> it = ht4.l0.getUpdateSQLs(com.tencent.mm.contact.l.f61773z2, "bottlecontact", a0Var).iterator();
        while (it.hasNext()) {
            a0Var.i("bottlecontact", it.next());
        }
        Iterator<String> it5 = ht4.l0.getUpdateSQLs(com.tencent.mm.contact.l.f61773z2, "rcontact", a0Var).iterator();
        while (it5.hasNext()) {
            a0Var.i("rcontact", it5.next());
        }
        for (String str : f183659k) {
            a0Var.i("rcontact", str);
        }
        this.f183662d = a0Var;
    }

    public static String M() {
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        return "( (type & 1!=0) and type & 8=0" + nt0.b2.c(gl.d4.COL_USERNAME, new String[]{"@chatroom", "@im.chatroom"}, new String[0]) + ")";
    }

    public static String S() {
        StringBuilder sb6 = new StringBuilder(" where (type & 1!=0) and type & 32=0   and ");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        sb6.append("type & 8=0" + nt0.b2.b(gl.d4.COL_USERNAME, "@openim", false, new String[0]));
        return sb6.toString();
    }

    public static String a0(String str) {
        return d3.E3(str) ? "bottlecontact" : "rcontact";
    }

    public static String b0() {
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        return "( (type & 1!=0) and type & 8=0" + nt0.b2.b(gl.d4.COL_USERNAME, "@talkroom", false, new String[0]) + ")";
    }

    public static String t(boolean z16, boolean z17) {
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        String str = ((" where (" + (z16 ? "type & 1!=0 or type & 16!=0" : "type & 1!=0") + ")") + " and type & 32=0 ") + " and type & 8 =0 ";
        if (!z17) {
            com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
            str = str + " and verifyFlag & 8 =0 ";
        }
        return str + " and deleteFlag = 0";
    }

    public Cursor A(String str, String str2, List list, List list2, boolean z16, boolean z17) {
        String str3 = "select username ,nickname ,alias,conRemark,verifyFlag,showHead,weiboFlag,rowid ,deleteFlag,lvbuff,descWordingId,openImAppid from rcontact " + I(str, str2, list) + N(list2) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        ht4.i0 i0Var = this.f183662d;
        if (!z16) {
            return ((xu4.a0) i0Var).a(str3, null, 4);
        }
        yu4.k[] kVarArr = new yu4.k[2];
        StringBuilder sb6 = new StringBuilder("select username ,nickname ,alias,conRemark,verifyFlag,showHead,weiboFlag,rowid ,deleteFlag,lvbuff,descWordingId,openImAppid from rcontact ");
        sb6.append(G(list, z17));
        com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
        sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        Cursor cursorA = ((xu4.a0) i0Var).a(sb6.toString(), null, 4);
        Cursor cursorA2 = ((xu4.a0) i0Var).a(str3, null, 4);
        if (!(cursorA instanceof yu4.k) || !(cursorA2 instanceof yu4.k)) {
            return xu4.d.a();
        }
        kVarArr[0] = (yu4.k) cursorA;
        kVarArr[1] = (yu4.k) cursorA2;
        return new yu4.g(kVarArr);
    }

    public Cursor B(List list) {
        nh5.a.g(null, list.size() > 0);
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where username IN (");
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (i16 == list.size() - 1) {
                sb6.append(" '");
                sb6.append((String) list.get(i16));
                sb6.append("'");
            } else {
                sb6.append(" '");
                sb6.append((String) list.get(i16));
                sb6.append("',");
            }
        }
        sb6.append(" ) order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        return ((xu4.a0) this.f183662d).a(sb6.toString(), null, 0);
    }

    public Cursor C(List list) {
        nh5.a.g(null, list.size() > 0);
        String str = "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where (";
        for (int i16 = 0; i16 < list.size(); i16++) {
            str = i16 != list.size() - 1 ? str + "username = '" + ((String) list.get(i16)) + "' OR " : str + "username = '" + ((String) list.get(i16)) + "'";
        }
        String str2 = str + ") order by case username ";
        for (int i17 = 0; i17 < list.size(); i17++) {
            str2 = str2 + " when '" + ((String) list.get(i17)) + "' then " + i17;
        }
        return ((xu4.a0) this.f183662d).a(str2 + " end", null, 0);
    }

    public Cursor D() {
        return ((xu4.a0) this.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where rowid = -1", null, 0);
    }

    public Cursor E(List list, boolean z16) {
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact ");
        sb6.append(G(list, z16));
        com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
        sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getFavCursor favourSql = %s", string);
        return ((xu4.a0) this.f183662d).a(string, null, 0);
    }

    public Cursor F(List list, boolean z16) {
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact ");
        sb6.append(((t(false, z16) + " AND " + f183661m) + nt0.b2.b(gl.d4.COL_USERNAME, "@openim", true, new String[0])) + o(list));
        com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
        sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getFavCursorWithoutOpenIM favourSql = %s", string);
        return ((xu4.a0) this.f183662d).a(string, null, 0);
    }

    public String G(List list, boolean z16) {
        return (t(false, z16) + " AND " + f183661m) + o(list);
    }

    public List H(List list) {
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactStorage", "getFilterList: but white list is empty", null);
            return new LinkedList();
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedList linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("username='");
        sb6.append((String) list.get(0));
        sb6.append("'");
        for (int i16 = 1; i16 < list.size(); i16++) {
            sb6.append(" or username='");
            sb6.append((String) list.get(i16));
            sb6.append("'");
        }
        String string = sb6.toString();
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        String str = String.format("select %s from %s where (%s) and (%s & %d != 0)  order by %s", gl.d4.COL_USERNAME, "rcontact", string, "type", 1, "showHead asc, pyInitial asc, quanPin asc, nickname asc, username asc ");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getFilterList: sql is %s", str);
        Cursor cursorA = ((xu4.a0) this.f183662d).a(str, null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                linkedList.add(cursorA.getString(0));
            }
            cursorA.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getFilerList: use time[%d ms] whiteList[%s], usernameList[%s]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), list, linkedList.toString());
        return linkedList;
    }

    public String I(String str, String str2, List list) {
        String string;
        if (str == null || str.equals("@all.android")) {
            string = "" + t(true, false);
        } else if (str.equals("@all.contact.android")) {
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0  ";
        } else if (str.equals("@all.chatroom.contact")) {
            StringBuilder sb6 = new StringBuilder("");
            StringBuilder sb7 = new StringBuilder("(type & 1!=0");
            ht4.e0 e0Var2 = com.tencent.mm.contact.l.f61773z2;
            sb7.append(nt0.b2.c(gl.d4.COL_USERNAME, new String[]{"@chatroom", "@im.chatroom"}, new String[0]));
            sb7.append(")");
            sb6.append((" where (" + sb7.toString() + ") and ") + "type & 32=0 ");
            string = sb6.toString();
        } else if (str.equals("@all.contact.without.chatroom")) {
            StringBuilder sb8 = new StringBuilder("");
            String strT = t(false, false);
            nh5.a.g(null, strT != null && strT.length() > 0);
            StringBuilder sb9 = new StringBuilder(" or (");
            sb9.append(b0());
            sb9.append(") or (");
            StringBuilder sb10 = new StringBuilder("type & 8=0");
            ht4.e0 e0Var3 = com.tencent.mm.contact.l.f61773z2;
            sb10.append(nt0.b2.b(gl.d4.COL_USERNAME, "@openim", false, new String[0]));
            sb9.append(sb10.toString());
            sb9.append(")");
            sb8.append(strT + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, sb9.toString()));
            string = sb8.toString();
        } else if (str.equals("@all.contact.without.chatroom.without.openim") || str.equals("@all.contact.without.chatroom.without.openim.without.openimfavour")) {
            StringBuilder sb11 = new StringBuilder("");
            String strT2 = t(false, false);
            nh5.a.g(null, strT2 != null && strT2.length() > 0);
            sb11.append(strT2 + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, " or (" + b0() + ')'));
            string = sb11.toString();
        } else if (str.equals("@black.android")) {
            ht4.e0 e0Var4 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 8!=0 and type >= 8";
        } else if (str.equals("@werun.black.android")) {
            ht4.e0 e0Var5 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 524288!=0";
        } else if (str.equals("@tophistory.black.android")) {
            ht4.e0 e0Var6 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 131072!=0";
        } else if (str.equals("@tophistory.unlike.android")) {
            ht4.e0 e0Var7 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 262144!=0";
        } else if (str.equals("@social.black.android")) {
            ht4.e0 e0Var8 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0   and type & 8388608!=0";
        } else if (str.equals("@sns.black.android")) {
            ht4.e0 e0Var9 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0   and type & 256!=0";
        } else if (str.equals("@sns.unlike.android")) {
            ht4.e0 e0Var10 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0   and type & 1048576!=0";
        } else if (str.equals("@finder.block.his.liked.android")) {
            ht4.e0 e0Var11 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0   and type & 33554432!=0";
        } else if (str.equals("@finder.block.my.liked.android")) {
            ht4.e0 e0Var12 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1!=0) and type & 32=0   and type & 134217728!=0";
        } else if (str.equals("@t.qq.com")) {
            string = " where username like '%@t.qq.com'";
        } else if (str.equals("@domain.android")) {
            StringBuilder sb12 = new StringBuilder("");
            String strT3 = t(true, false);
            nh5.a.g(null, strT3 != null && strT3.length() > 0);
            sb12.append(strT3 + " and domainList like '%" + str2 + "%'");
            string = sb12.toString();
        } else if (str.equals("@micromsg.qq.com")) {
            StringBuilder sb13 = new StringBuilder("");
            String strT4 = t(false, false);
            nh5.a.g(null, strT4 != null && strT4.length() > 0);
            sb13.append(strT4 + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, " or (" + M() + ')', " or (" + b0() + ')'));
            string = sb13.toString();
        } else if (str.equals("@micromsg.no.verify.biz.qq.com")) {
            StringBuilder sb14 = new StringBuilder("");
            ht4.e0 e0Var13 = com.tencent.mm.contact.l.f61773z2;
            com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
            sb14.append(" where (type & 1 !=0 ) and type & 32 =0 and type & 8 =0 and verifyFlag & 8 =0" + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, " or (" + M() + ')'));
            string = sb14.toString();
        } else if (str.equals("@micromsg.with.all.biz.qq.com")) {
            StringBuilder sb15 = new StringBuilder("");
            ht4.e0 e0Var14 = com.tencent.mm.contact.l.f61773z2;
            nh5.a.g(null, " where (type & 1 !=0 ) and type & 32 =0 and type & 8 =0".length() > 0);
            sb15.append(" where (type & 1 !=0 ) and type & 32 =0 and type & 8 =0" + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, " or (" + M() + ')'));
            string = sb15.toString();
        } else if (str.equals("@micromsg.with.all.biz.qq.com.openim")) {
            StringBuilder sb16 = new StringBuilder("");
            ht4.e0 e0Var15 = com.tencent.mm.contact.l.f61773z2;
            nh5.a.g(null, " where (type & 1 !=0 ) and type & 32 =0 and type & 8 =0".length() > 0);
            sb16.append(" where (type & 1 !=0 ) and type & 32 =0 and type & 8 =0" + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, " or (" + M() + ')', " or ((username like '%@openim'))"));
            string = sb16.toString();
        } else if (str.equals("@qqim")) {
            StringBuilder sb17 = new StringBuilder("");
            String strT5 = t(false, false);
            nh5.a.g(null, strT5 != null && strT5.length() > 0);
            sb17.append(strT5 + nt0.b2.b(gl.d4.COL_USERNAME, "@qqim", false, new String[0]));
            string = sb17.toString();
        } else if (str.equals("@all.chatroom")) {
            ht4.e0 e0Var16 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1 !=0 or type & 2 !=0 or type & 4 !=0 or 1) ";
        } else if (str.equals("@verify.contact")) {
            ht4.e0 e0Var17 = com.tencent.mm.contact.l.f61773z2;
            com.tencent.mm.sdk.platformtools.u2 u2Var2 = d3.F2;
            string = " where (type & 1 != 0 and verifyFlag & 16 != 0) ";
        } else if (str.equals("@biz.contact")) {
            ht4.e0 e0Var18 = com.tencent.mm.contact.l.f61773z2;
            com.tencent.mm.sdk.platformtools.u2 u2Var3 = d3.F2;
            string = " where (type & 1 != 0 and verifyFlag & 8 != 0) ";
        } else if (str.equals("@all.weixin.android")) {
            ht4.e0 e0Var19 = com.tencent.mm.contact.l.f61773z2;
            string = " where (type & 1 != 0 or  (username not like '%@qqim' and username not like '%@qr' and username not like '%@bottle' and username not like '%@fb' and username not like '%@google' and username not like '%@t.qq.com' and username not like '%@t.sina.com' and username not like '%@t.sina.com')) ";
        } else if (str.equals("@openim.contact")) {
            string = "" + S();
        } else if (str.equals("@guardian.teenmode")) {
            ht4.e0 e0Var20 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 1073741824!=0 ";
        } else if (str.equals("@ward.teenmode")) {
            ht4.e0 e0Var21 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 536870912!=0 ";
        } else if (str.equals("@all.contact.without.chatroom.openim.openimfavour.snsblack.black.socialblack")) {
            StringBuilder sb18 = new StringBuilder("");
            String strT6 = t(false, false);
            ht4.e0 e0Var22 = com.tencent.mm.contact.l.f61773z2;
            String str3 = strT6 + " and type & 256=0 and type & 8388608=0";
            nh5.a.g(null, str3 != null && str3.length() > 0);
            String str4 = " or (" + b0() + ')';
            sb18.append((str3 + " and ( username not like '%@%'" + str4 + ")") + nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, str4));
            string = sb18.toString();
        } else if (str.equals("@convInBox")) {
            ht4.e0 e0Var23 = com.tencent.mm.contact.l.f61773z2;
            string = " where type & 268435456!=0 ";
        } else if (str.equals("wxid_wi_")) {
            string = " where username like 'wxid_wi_%'";
        } else {
            string = "" + t(false, false);
        }
        return string + o(list);
    }

    public Cursor J(int i16, boolean z16) {
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where (type & 1!=0) and type & 32=0   AND type & ");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        sb6.append(i16);
        sb6.append(" !=0  AND type >= ");
        sb6.append(i16);
        String string = sb6.toString();
        if (z16) {
            string = string + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        }
        return ((xu4.a0) this.f183662d).a(string, null, 0);
    }

    public Cursor K() {
        StringBuilder sb6 = new StringBuilder("select username ,nickname ,alias,conRemark,verifyFlag,showHead,weiboFlag,rowid ,deleteFlag,lvbuff,descWordingId,openImAppid from rcontact  where type & 1 !=0 and type & 32 =0 and type & 8 =0 and verifyFlag & 8 = 0");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        sb6.append(nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, new String[0]));
        sb6.append(" or username = 'weixin'");
        return ((xu4.a0) this.f183662d).a(sb6.toString(), null, 2);
    }

    public d3 L(String str) {
        d3 d3Var = (d3) ((on0.f) this.f183665g).i(str);
        if (d3Var != null) {
            return d3Var;
        }
        return null;
    }

    public final String N(List list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            sb6.append(" or username = '");
            sb6.append(str);
            sb6.append("'");
        }
        return sb6.toString();
    }

    public int O(String[] strArr, String... strArr2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("select count(username) from rcontact where type & 1 !=0 and type & 32 =0 and type & 8 =0 and verifyFlag & 8 = 0 ");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        int i16 = 0;
        sb6.append(nt0.b2.b(gl.d4.COL_USERNAME, "@micromsg.qq.com", false, new String[0]));
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (!"weixin".equals(str)) {
                    sb6.append(" and rcontact.username != '");
                    sb6.append(str);
                    sb6.append("'");
                }
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!"weixin".equals(str2)) {
                    sb6.append(" and rcontact.username != '");
                    sb6.append(str2);
                    sb6.append("'");
                }
            }
        }
        sb6.append(" or username = 'weixin'");
        String string = sb6.toString();
        Cursor cursorA = ((xu4.a0) this.f183662d).a(string, null, 2);
        if (cursorA != null && cursorA.moveToFirst()) {
            i16 = cursorA.getInt(0);
            cursorA.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getNormalContactCount, sql:%s, result:%d, time:%d", string, Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return i16;
    }

    public final String P(List list) {
        String strN = N(list);
        int iIndexOf = strN.indexOf("or");
        return iIndexOf <= 2 ? strN.substring(iIndexOf + 2) : strN;
    }

    public List Q() {
        String str = " select openImAppid from rcontact" + S() + " group by openImAppid ";
        ht4.i0 i0Var = this.f183662d;
        Cursor cursorA = ((xu4.a0) i0Var).a(str, null, 4);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            String string = cursorA.getString(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                arrayList.add("'" + string + "'");
            }
        }
        cursorA.close();
        LinkedList linkedList = new LinkedList();
        if (arrayList.size() > 0) {
            Cursor cursorA2 = ((xu4.a0) i0Var).a(" select acctTypeId from OpenIMAppIdInfo where appid in (" + com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ",") + ") group by acctTypeId", null, 4);
            if (cursorA2.moveToFirst()) {
                do {
                    String string2 = cursorA2.getString(0);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                        linkedList.add(string2);
                    }
                } while (cursorA2.moveToNext());
            }
            cursorA2.close();
        }
        return linkedList;
    }

    public Cursor R(List list, String str, List list2) {
        return ((xu4.a0) this.f183662d).a(g("select rcontact.username ,rcontact.nickname ,rcontact.alias,rcontact.conRemark,rcontact.verifyFlag,rcontact.showHead,rcontact.weiboFlag,rcontact.rowid ,rcontact.deleteFlag,rcontact.lvbuff,rcontact.descWordingId, rcontact.openImAppid,  OpenIMWordingInfo.wording, OpenIMWordingInfo.quanpin  from rcontact left join OpenIMWordingInfo on rcontact.descWordingId=OpenIMWordingInfo.wordingId and rcontact.openImAppid = OpenIMWordingInfo.appid ", list, str, list2) + " order by OpenIMWordingInfo.quanpin IS NULL, OpenIMWordingInfo.quanpin ", null, 4);
    }

    public String T(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return (((((((" and (conRemark like '%" + str + "%' or ") + "conRemarkPYFull like '%" + str + "%' or ") + "conRemarkPYShort like '%" + str + "%' or ") + "alias like '%" + str + "%' or ") + "username like '%" + str + "%' or ") + "nickname like '%" + str + "%' or ") + "pyInitial like '%" + str + "%' or ") + "quanPin like '%" + str + "%' )";
    }

    public Cursor U(String[] strArr, String str, String str2, String str3, List list) {
        return ((xu4.a0) this.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact " + I(str2, str3, list) + c0(strArr) + T(str) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ", null, 0);
    }

    public Cursor V(String[] strArr, String str, String str2, List list, List list2) {
        if (strArr == null || strArr.length == 0) {
            return xu4.d.a();
        }
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact ");
        sb6.append(I(str, str2, list2));
        sb6.append(c0(strArr));
        String str3 = "";
        if (str2 != null && !str2.equals("")) {
            String str4 = " and (";
            if (list != null && list.size() != 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    str4 = str4 + "username = '" + ((String) it.next()) + "' or ";
                }
            }
            str3 = (((((((str4 + "conRemark like '%" + str2 + "%' or ") + "conRemarkPYFull like '%" + str2 + "%' or ") + "conRemarkPYShort like '%" + str2 + "%' or ") + "alias like '%" + str2 + "%' or ") + "username like '%" + str2 + "%' or ") + "nickname like '%" + str2 + "%' or ") + "pyInitial like '%" + str2 + "%' or ") + "quanPin like '%" + str2 + "%' )";
        }
        sb6.append(str3);
        sb6.append(" order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", string, null);
        return ((xu4.a0) this.f183662d).a(string, null, 0);
    }

    public Cursor W(String[] strArr, String str, String str2, List list) {
        String str3 = "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact " + I(str, str2, list) + c0(strArr);
        if (strArr != null && strArr.length > 0) {
            str3 = str3 + " order by 1=1 ";
            for (String str4 : strArr) {
                str3 = str3 + ",username='" + str4 + "' desc";
            }
        }
        return ((xu4.a0) this.f183662d).a(str3, null, 0);
    }

    public String X(String str) {
        d3 d3VarV = v(str);
        if (d3VarV == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "getSendMsgTicket ca == null", null);
            return "";
        }
        Object[] objArr = new Object[2];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        String strF1 = d3VarV.f1();
        objArr[1] = Integer.valueOf((strF1 != null ? strF1 : "").length());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getSendMsgTicket %s %s", objArr);
        return d3VarV.f1();
    }

    public int[] Y(List list) {
        String str = "select distinct showHead from rcontact  where (" + P(list) + ")  order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        System.currentTimeMillis();
        Cursor cursorA = ((xu4.a0) this.f183662d).a(str, null, 0);
        System.currentTimeMillis();
        System.currentTimeMillis();
        int count = cursorA.getCount() >= 0 ? cursorA.getCount() : 0;
        System.currentTimeMillis();
        int[] iArr = new int[count];
        if (cursorA.getCount() > 0) {
            for (int i16 = 0; i16 < count; i16++) {
                cursorA.moveToPosition(i16);
                iArr[i16] = cursorA.getInt(0);
            }
        }
        cursorA.close();
        return iArr;
    }

    public int[] Z(String[] strArr, String str, String str2, String str3, List list) {
        String str4 = "select distinct showHead from rcontact " + I(str, str2, list) + c0(strArr) + T(str3) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        System.currentTimeMillis();
        Cursor cursorA = ((xu4.a0) this.f183662d).a(str4, null, 0);
        System.currentTimeMillis();
        System.currentTimeMillis();
        int count = cursorA.getCount() >= 0 ? cursorA.getCount() : 0;
        System.currentTimeMillis();
        int[] iArr = new int[count];
        if (cursorA.getCount() > 0) {
            for (int i16 = 0; i16 < count; i16++) {
                cursorA.moveToPosition(i16);
                iArr[i16] = cursorA.getInt(0);
            }
        }
        cursorA.close();
        return iArr;
    }

    public final String c0(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        int i16 = 0;
        if (strArr.length < 500) {
            String str = " and (";
            while (i16 < strArr.length) {
                if (i16 > 0) {
                    str = str + " or ";
                }
                str = str + "username = '" + strArr[i16] + "' ";
                i16++;
            }
            return str + " )";
        }
        if (strArr.length == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        while (i16 < strArr.length) {
            if (i16 == strArr.length - 1) {
                sb6.append(" '" + strArr[i16].trim() + "' ");
            } else {
                sb6.append(" '" + strArr[i16].trim() + "' ,");
            }
            i16++;
        }
        return (" and username in (" + sb6.toString() + ") ") + "";
    }

    @Override // ht4.y0
    public void d(ht4.w0 w0Var) {
        Iterator it = ((zq.c) zq.g.f(g7.class)).all().iterator();
        while (it.hasNext()) {
            ((g7) ((zq.q) it.next()).get()).g(w0Var.f264847a, this, w0Var.f264848b);
        }
    }

    public Cursor d0(String str, String str2, List list, boolean z16) {
        String str3 = "select username from rcontact " + I(str, str2, list);
        if (z16) {
            str3 = str3 + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        }
        return ((xu4.a0) this.f183662d).a(str3, null, 0);
    }

    public d3 e0(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        d3 d3Var = new d3();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d3.E3(str) ? "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from bottlecontact" : "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact");
        sb6.append(" where username=");
        sb6.append(xu4.a0.q(str));
        sb6.append(" or encryptUsername=");
        sb6.append(xu4.a0.q(str));
        Cursor cursorA = ((xu4.a0) this.f183662d).a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var.convertFrom(cursorA);
            i(d3Var);
            d3Var.L4();
        }
        cursorA.close();
        return d3Var;
    }

    @Override // ht4.y0
    public boolean f() {
        ht4.i0 i0Var = this.f183662d;
        if (i0Var != null && !((xu4.a0) i0Var).m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = i0Var == null ? "null" : Boolean.valueOf(((xu4.a0) i0Var).m());
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public d3 f0(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        d3 d3VarL = L(str);
        if (d3VarL != null) {
            return d3VarL;
        }
        d3 d3Var = new d3();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d3.E3(str) ? "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from bottlecontact" : "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact");
        sb6.append(" where username=");
        sb6.append(xu4.a0.q(str));
        sb6.append(" or encryptUsername=");
        sb6.append(xu4.a0.q(str));
        Cursor cursorA = ((xu4.a0) this.f183662d).a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var.convertFrom(cursorA);
            i(d3Var);
            r0(d3Var, false);
        }
        cursorA.close();
        return d3Var;
    }

    public final String g(String str, List list, String str2, List list2) {
        String str3 = (str + " and OpenIMWordingInfo.language='" + str2 + "' ") + S();
        String str4 = "";
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            String str5 = "";
            while (it.hasNext()) {
                String str6 = (String) it.next();
                str5 = (str5.equals("") ? str5.concat(" and (") : str5.concat(" or ")) + "openImAppid == '" + str6 + "'";
            }
            str4 = str5 + " )";
        }
        return (str3 + str4) + o(list);
    }

    public d3 g0(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        d3 d3Var = this.f183667i.get(str);
        if (d3Var != null) {
            r0(d3Var, false);
            return d3Var;
        }
        d3 d3Var2 = new d3();
        Cursor cursorA = ((xu4.a0) this.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact where alias=" + xu4.a0.q(str), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var2.convertFrom(cursorA);
            i(d3Var2);
            r0(d3Var2, false);
        }
        cursorA.close();
        d3Var2.L4();
        return d3Var2;
    }

    public boolean h(String str) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (!str.contains("@") || str.endsWith("@stranger"))) {
            on0.f fVar = (on0.f) this.f183666h;
            Integer num = (Integer) fVar.get(str);
            if (num != null) {
                return (num.intValue() & 1) != 0;
            }
            d3 d3VarN = n(str, true);
            if (d3VarN != null && (d3VarN.h1().equals(str) || str.equals(d3VarN.Q0()))) {
                fVar.j(str, Integer.valueOf(d3VarN.getType()));
                return (d3VarN.getType() & 1) != 0;
            }
            fVar.j(str, 0);
        }
        return false;
    }

    public boolean h0(d3 d3Var) {
        return i0(d3Var) > 0;
    }

    public final void i(d3 d3Var) {
        Map map = this.f183664f;
        if (map == null || Process.myTid() != this.f183663e) {
            return;
        }
        String strH1 = d3Var.h1();
        int type = d3Var.getType();
        Integer num = (Integer) map.get(strH1);
        if (num != null && (type & 1) == 0 && (num.intValue() & 1) != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactStorage", "Non-contact bug found: " + strH1, null);
            ql3.f.INSTANCE.c(21019, 0, 0, 25601, "", strH1);
        }
        map.put(strH1, Integer.valueOf(type));
    }

    public int i0(d3 d3Var) {
        String str;
        String strH1 = d3Var.h1();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        if (strH1.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "FATAL ERROR, invalid contact, empty username", null);
            return -1;
        }
        d3Var.Y1(d3Var.h2());
        d3Var.n3(d3Var.i2());
        n3 n3Var = this.f183667i;
        n3Var.o0(this, d3Var);
        int iG0 = n3Var.g0(d3Var, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "insert extensions replace=%s %s", Integer.valueOf(iG0), d3Var.h1());
        if (iG0 < 0) {
            ContentValues contentValuesConvertTo = d3Var.convertTo();
            long jCurrentTimeMillis = System.currentTimeMillis();
            iG0 = (int) ((xu4.a0) this.f183662d).y(a0(d3Var.h1()), com.tencent.mm.contact.l.f61773z2.f264826b, contentValuesConvertTo, false);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            boolean z17 = vs4.c.f385905a;
            ql3.f.INSTANCE.m(463, z17 ? 11 : 14, z17 ? 12 : 15, iCurrentTimeMillis, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "insert: username=%s, showHead=%d, verifyFlag=%d, ret=:%d take[%s]ms fg:%b", d3Var.h1(), Integer.valueOf(d3Var.c1()), Integer.valueOf(d3Var.l1()), Integer.valueOf(iG0), Integer.valueOf(iCurrentTimeMillis), Boolean.valueOf(z17));
            if (iG0 != -1) {
                d3Var.f61774x2 = iG0;
                r0(d3Var, false);
                l(2, this, d3Var.h1(), d3Var);
                String username = d3Var.h1();
                int iL1 = d3Var.l1();
                int type = d3Var.getType();
                int i16 = d3Var.f248408q1;
                int i17 = d3Var.T;
                kotlin.jvm.internal.o.g(username, "username");
                mh0.g gVar = mh0.g.f304931a;
                mh0.a aVarF = gVar.f(username);
                gVar.j(username, new mh0.a(iL1, type, i16, i17, (aVarF == null || (str = aVarF.f304924e) == null) ? "" : str));
                return iG0;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "insert failed: username=%s", d3Var.h1());
        }
        return iG0;
    }

    public int j(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "delCmdBuf failed user is null", null);
            return -1;
        }
        return ((xu4.a0) this.f183662d).delete("ContactCmdBuf", "username=?", new String[]{"" + str});
    }

    public boolean j0(String str) {
        d3 d3VarN = n(str, true);
        return (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1()) || !d3VarN.h1().equals(str)) ? false : true;
    }

    public int k(String str) {
        nh5.a.g(null, str.length() > 0);
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        k0(str);
        d3 d3Var = new d3(str);
        d3Var.setType(0);
        d3Var.b2(0L);
        d3Var.c2("fake_" + System.currentTimeMillis());
        d3Var.P1("fake_" + System.currentTimeMillis());
        d3Var.j3(0);
        ht4.i0 i0Var = this.f183662d;
        int iE = ((xu4.a0) i0Var).e(a0(str), d3Var.convertTo(), "username=?", new String[]{"" + str});
        j(str);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactStorage", "delete (because the talker id , dk just mark it  disappear .) user:%s res:%s %s", str, Integer.valueOf(iE), new com.tencent.mm.sdk.platformtools.c4());
        if (iE == 0) {
            return iE;
        }
        l(5, this, str, d3Var);
        return iE;
    }

    public void k0(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        ((on0.f) this.f183665g).remove(str);
        ((on0.f) this.f183666h).remove(str);
    }

    public void l(int i16, ht4.y0 y0Var, Object obj, Object obj2) {
        ht4.w0 w0Var = new ht4.w0(this, i16, y0Var, obj, obj2);
        ht4.t0 t0Var = this.f264851c;
        t0Var.d(w0Var);
        t0Var.c();
        kt4.e eVar = gl.b2.f248392w2;
        String str = (String) obj;
        d3 d3Var = (d3) obj2;
        eVar.getClass();
        if (str != null) {
            if ((wk5.n0.K(str) ^ true ? str : null) != null) {
                kt4.b bVar = i16 != 2 ? (i16 == 3 || i16 == 4) ? kt4.b.f294021d : i16 != 5 ? kt4.b.f294019b : kt4.b.f294022e : kt4.b.f294020c;
                kt4.c cVar = new kt4.c(bVar, str, eVar.getLogTag());
                cVar.f294028d = d3Var;
                eVar.notify(cVar);
            }
        }
    }

    public boolean l0(d3 d3Var) {
        String str;
        nh5.a.g("contact NULL !", d3Var != null);
        if (!(d3Var != null && d3Var.f61775y2 > 0)) {
            return true;
        }
        d3Var.Y1(d3Var.h2());
        d3Var.n3(d3Var.i2());
        n3 n3Var = this.f183667i;
        n3Var.o0(this, d3Var);
        boolean z16 = n3Var.g0(d3Var, false) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[replace] ret:%s username=%s, showHead=%d, verifyFlag=%d", Boolean.valueOf(z16), d3Var.h1(), Integer.valueOf(d3Var.c1()), Integer.valueOf(d3Var.l1()));
        if (!z16) {
            ContentValues contentValuesConvertTo = d3Var.convertTo();
            int i16 = (int) d3Var.f61774x2;
            if (i16 > 0) {
                contentValuesConvertTo.put("rowid", Integer.valueOf(i16));
            }
            z16 = ((xu4.a0) this.f183662d).d(a0(d3Var.h1()), com.tencent.mm.contact.l.f61773z2.f264826b, contentValuesConvertTo) > 0;
        }
        k0(d3Var.h1());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(d3Var.Q0())) {
            k0(d3Var.Q0());
        }
        if (!z16) {
            return false;
        }
        String username = d3Var.h1();
        int iL1 = d3Var.l1();
        int type = d3Var.getType();
        int i17 = d3Var.f248408q1;
        int i18 = d3Var.T;
        kotlin.jvm.internal.o.g(username, "username");
        mh0.g gVar = mh0.g.f304931a;
        mh0.a aVarF = gVar.f(username);
        if (aVarF == null || (str = aVarF.f304924e) == null) {
            str = "";
        }
        gVar.j(username, new mh0.a(iL1, type, i17, i18, str));
        l(4, this, d3Var.h1(), d3Var);
        return true;
    }

    public d3 m(String str) {
        return n(str, true);
    }

    public boolean m0(d3 d3Var) {
        return j0(d3Var.h1()) ? o0(d3Var.h1(), d3Var) == 0 : i0(d3Var) >= 0;
    }

    public final d3 n(String str, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[get]username = %s", str);
            return null;
        }
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        d3 d3VarL = L(str);
        if (d3VarL != null) {
            return d3VarL.t3();
        }
        d3 d3Var = this.f183667i.get(str);
        if (d3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[get]extensions:%s %s", str, Integer.valueOf(d3Var.getType()));
            r0(d3Var, false);
            return d3Var;
        }
        d3 d3Var2 = new d3();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d3.E3(str) ? "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from bottlecontact" : "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact");
        sb6.append(" where username=");
        sb6.append(xu4.a0.q(str));
        sb6.append(" or encryptUsername=");
        sb6.append(xu4.a0.q(str));
        Cursor cursorA = ((xu4.a0) this.f183662d).a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var2.convertFrom(cursorA);
            cursorA.close();
            d3Var2.L4();
            r0(d3Var2, false);
            i(d3Var2);
        } else {
            cursorA.close();
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[get]getRaw:%s %s", str, Integer.valueOf(d3Var2.getType()));
        }
        return d3Var2;
    }

    public void n0(boolean z16) {
        if (z16) {
            this.f183663e = Process.myTid();
            this.f183664f = new HashMap();
        } else {
            this.f183663e = 0;
            this.f183664f = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "setNewInit: " + this.f183663e, null);
    }

    public final String o(List list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0((String) list.get(i16))) {
                if (i16 == list.size() - 1) {
                    sb6.append(" '" + ((String) list.get(i16)).trim() + "' ");
                } else {
                    sb6.append(" '" + ((String) list.get(i16)).trim() + "' ,");
                }
            }
        }
        return (" and username not in (" + sb6.toString() + ") ") + "";
    }

    public int o0(String str, d3 d3Var) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "begin to update contact :%s, usernameFlag=%d", str, Long.valueOf(d3Var.i1()));
        if (!(d3Var.f61775y2 > 0)) {
            return 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        d3Var.Y1(d3Var.h2());
        d3Var.n3(d3Var.i2());
        n3 n3Var = this.f183667i;
        n3Var.o0(this, d3Var);
        int iG0 = n3Var.g0(d3Var, true);
        if (iG0 < 0) {
            ContentValues contentValuesConvertTo = d3Var.convertTo();
            int i16 = (int) d3Var.f61774x2;
            if (i16 > 0) {
                contentValuesConvertTo.put("rowid", Integer.valueOf(i16));
            }
            if (contentValuesConvertTo.size() > 0) {
                ht4.i0 i0Var = this.f183662d;
                iG0 = ((xu4.a0) i0Var).e(a0(str), contentValuesConvertTo, "username=?", new String[]{"" + str});
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "[update] ret=%s username=%s, showHead=%d, verifyFlag=%d, type=%d, usernameFlag=%d, take[%d]ms", Integer.valueOf(iG0), d3Var.h1(), Integer.valueOf(d3Var.c1()), Integer.valueOf(d3Var.l1()), Integer.valueOf(d3Var.getType()), Long.valueOf(d3Var.i1()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        k0(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(d3Var.Q0())) {
            k0(d3Var.Q0());
        }
        if (iG0 != 0) {
            l(4, this, d3Var.h1(), d3Var);
            String username = d3Var.h1();
            int iL1 = d3Var.l1();
            int type = d3Var.getType();
            int i17 = d3Var.f248408q1;
            int i18 = d3Var.T;
            kotlin.jvm.internal.o.g(username, "username");
            mh0.g gVar = mh0.g.f304931a;
            mh0.a aVarF = gVar.f(username);
            gVar.j(username, new mh0.a(iL1, type, i17, i18, (aVarF == null || (str2 = aVarF.f304924e) == null) ? "" : str2));
        }
        return iG0;
    }

    public d3 p(long j16) {
        d3 d3Var = null;
        if (j16 <= 0) {
            return null;
        }
        Cursor cursorA = ((xu4.a0) this.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where rowid=" + j16, null, 2);
        if (cursorA.moveToFirst()) {
            d3Var = new d3();
            d3Var.convertFrom(cursorA);
            i(d3Var);
            r0(d3Var, false);
        }
        cursorA.close();
        if (d3Var != null) {
            d3Var.L4();
        }
        return d3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int p0(java.lang.String r18, com.tencent.mm.storage.d3 r19) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.o3.p0(java.lang.String, com.tencent.mm.storage.d3):int");
    }

    public d3 q(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        d3 d3VarL = L(str);
        if (d3VarL != null) {
            d3VarL.L4();
            return d3VarL;
        }
        d3 d3Var = this.f183667i.get(str);
        if (d3Var != null) {
            r0(d3Var, false);
            return d3Var;
        }
        d3 d3Var2 = new d3();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d3.E3(str) ? "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from bottlecontact" : "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact");
        sb6.append(" where username=");
        sb6.append(xu4.a0.q(str));
        Cursor cursorA = ((xu4.a0) this.f183662d).a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var2.convertFrom(cursorA);
            i(d3Var2);
            r0(d3Var2, false);
        }
        cursorA.close();
        d3Var2.L4();
        return d3Var2;
    }

    public int q0(String str, String str2) {
        Object[] objArr = new Object[2];
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = Integer.valueOf((str2 != null ? str2 : "").length());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "updateSendMsgTicketByUser %s %s", objArr);
        d3 d3VarV = v(str);
        if (d3VarV == null || com.tencent.mm.sdk.platformtools.x8.D0(d3VarV.f1(), str2)) {
            return 0;
        }
        d3VarV.a2(str2);
        return o0(str, d3VarV);
    }

    public Cursor r() {
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where ");
        StringBuilder sb7 = new StringBuilder("type & 8=0");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        sb7.append(nt0.b2.b(gl.d4.COL_USERNAME, "@chatroom", false, new String[0]));
        sb6.append(sb7.toString());
        return ((xu4.a0) this.f183662d).a(sb6.toString(), null, 0);
    }

    public void r0(d3 d3Var, boolean z16) {
        if (d3Var == null || d3Var.h1() == null) {
            return;
        }
        if (d3Var.getType() != 0 || z16) {
            ((on0.f) this.f183665g).j(d3Var.h1(), d3Var);
            ((on0.f) this.f183666h).j(d3Var.h1(), Integer.valueOf(d3Var.getType()));
        }
    }

    public byte[] s(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "getCmdbuf failed user is null", null);
            return null;
        }
        e3 e3Var = new e3();
        Cursor cursorK = ((xu4.a0) this.f183662d).k("ContactCmdBuf", null, "username=?", new String[]{str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            e3Var.convertFrom(cursorK);
        }
        cursorK.close();
        byte[] bArr = e3Var.field_cmdbuf;
        if (bArr != null) {
            int length = bArr.length;
        }
        return e3Var.field_cmdbuf;
    }

    public long u(String str) {
        d3 d3VarN = n(str, true);
        if (d3VarN != null) {
            if (d3VarN.f61774x2 > 0) {
                return (int) r0;
            }
        }
        return -1L;
    }

    public d3 v(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || d3.E3(str)) {
            return null;
        }
        d3 d3Var = new d3();
        Cursor cursorA = ((xu4.a0) this.f183662d).a("select  *,rowid  from rcontact where username=" + xu4.a0.q(str) + " or encryptUsername=" + xu4.a0.q(str), null, 2);
        if (cursorA.moveToFirst()) {
            d3Var.convertFrom(cursorA);
            cursorA.close();
            d3Var.L4();
            i(d3Var);
            r0(d3Var, false);
        } else {
            cursorA.close();
        }
        return d3Var;
    }

    public int w(String str, String str2, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = "select count(username) from rcontact" + I(str, str2, list) + T(str2);
        Cursor cursorA = ((xu4.a0) this.f183662d).a(str3, null, 2);
        int i16 = 0;
        if (cursorA != null && cursorA.moveToFirst()) {
            i16 = cursorA.getInt(0);
            cursorA.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorage", "getCountByFilterType, sql:%s, count:%d, time:%d", str3, Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return i16;
    }

    public Cursor x(String str, String str2, List list) {
        return ((xu4.a0) this.f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact " + I(str, str2, list) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ", null, 0);
    }

    public Cursor y(String str, String str2, List list, List list2, boolean z16, boolean z17) {
        String str3 = "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact " + I(str, str2, list) + N(list2) + " order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        ht4.i0 i0Var = this.f183662d;
        if (!z16) {
            return ((xu4.a0) i0Var).a(str3, null, 0);
        }
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact ");
        sb6.append(G(list, z17));
        com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
        sb6.append(" order by case when verifyFlag & 8 != 0 then 0 else 1 end , showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ");
        return new MergeCursor(new Cursor[]{((xu4.a0) i0Var).a(sb6.toString(), null, 0), ((xu4.a0) i0Var).a(str3, null, 0)});
    }

    public Cursor z(List list, boolean z16) {
        String str = "select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where " + P(list);
        if (z16) {
            str = str + "  order by showHead asc,  case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
        }
        return ((xu4.a0) this.f183662d).a(str, null, 0);
    }
}
