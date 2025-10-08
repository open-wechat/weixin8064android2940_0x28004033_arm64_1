package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import com.tencent.mm.autogen.events.SnsLuckyCheckFilterEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.database.SQLiteStatement;
import com.tencent.wcdb.database.SQLiteTrace;
import gl.na;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class a2 extends ht4.l0 implements cw3.h0 {
    public static final String A;
    public static final String B;

    /* renamed from: n */
    public static final String f156199n;

    /* renamed from: s */
    public static final String f156204s;

    /* renamed from: t */
    public static final String f156205t;

    /* renamed from: u */
    public static final String f156206u;

    /* renamed from: v */
    public static final String f156207v;

    /* renamed from: w */
    public static final String f156208w;

    /* renamed from: x */
    public static final String f156209x;

    /* renamed from: y */
    public static final String f156210y;

    /* renamed from: z */
    public static final String f156211z;

    /* renamed from: d */
    public final k2 f156212d;

    /* renamed from: e */
    public final boolean f156213e;

    /* renamed from: f */
    public final String f156214f;

    /* renamed from: g */
    public final SQLiteTrace f156215g;

    /* renamed from: h */
    public static final String[] f156196h = {ht4.l0.getCreateSQLs(SnsInfo.info, na.TABLE_NAME)};

    /* renamed from: i */
    public static final String[] f156197i = {"snsId", "userName", "localFlag", "createTime", "head", "localPrivate", "type", "sourceType", "likeFlag", "pravited", "stringSeq", "content", "attrBuf", "postBuf", "rowid"};

    /* renamed from: m */
    public static final String[] f156198m = {"CREATE INDEX IF NOT EXISTS serverSnsNameIndex ON SnsInfo ( snsId )", "CREATE INDEX IF NOT EXISTS serverSnsTimeHeadIndex ON SnsInfo ( head )", "DROP INDEX IF EXISTS serverSnsTimeIndex", "DROP INDEX IF EXISTS serverSnsTimeSourceTypeIndex", "CREATE INDEX IF NOT EXISTS snsMultiIndex1 ON SnsInfo ( createTime,snsId,sourceType,type)", "CREATE INDEX IF NOT EXISTS snsMultiIndex2 ON SnsInfo ( sourceType,type,userName)", "CREATE INDEX IF NOT EXISTS snsMultiIndex3 ON SnsInfo ( userName,sourceType)", "CREATE INDEX IF NOT EXISTS snsLocalflagIndex ON SnsInfo ( localFlag )"};

    /* renamed from: o */
    public static String f156200o = " order by SnsInfo.createTime desc ,snsId desc";

    /* renamed from: p */
    public static String f156201p = " order by SnsInfo.createTime asc ,snsId asc";

    /* renamed from: q */
    public static String f156202q = " order by SnsInfo.head desc ,SnsInfo.createTime desc ";

    /* renamed from: r */
    public static String f156203r = " order by SnsInfo.head desc ,snsId desc";
    public static final String C = " (type = 7 ) ";
    public static final int D = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_sql_trace_report_threshold, 10);
    public static final boolean E = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_sql_trace_report_enable, false);
    public static final ArrayList F = i3(Arrays.asList(16, 32, 2, 8, 64, 128, 256, 512, 2048));
    public static final ArrayList G = i3(Arrays.asList(2, 4, 8, 16, 64, 128, 256));

    static {
        f156199n = "";
        f156209x = null;
        int i16 = 0;
        f156199n = "select ";
        while (true) {
            String[] strArr = f156197i;
            if (i16 >= strArr.length) {
                break;
            }
            if (i16 < strArr.length - 1) {
                f156199n += " " + strArr[i16] + ",";
            } else {
                f156199n += " " + strArr[i16] + " ";
            }
            i16++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "TIMELINE_SELECT_BEGIN " + f156199n, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = F.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if ((iIntValue & 16) != 0 && (iIntValue & 32) == 0 && (iIntValue & 512) == 0) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        String strX0 = x0(arrayList, "localFlag");
        f156204s = strX0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "auto optimalize sql %s", strX0);
        arrayList.clear();
        Iterator it5 = F.iterator();
        while (it5.hasNext()) {
            int iIntValue2 = ((Integer) it5.next()).intValue();
            if ((iIntValue2 & 32) != 0) {
                arrayList.add(Integer.valueOf(iIntValue2));
            }
        }
        String strX02 = x0(arrayList, "localFlag");
        f156206u = strX02;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "auto optimalize sql %s", strX02);
        arrayList.clear();
        Iterator it6 = F.iterator();
        while (it6.hasNext()) {
            int iIntValue3 = ((Integer) it6.next()).intValue();
            if ((iIntValue3 & 64) == 0 && (iIntValue3 & 32) != 0) {
                arrayList.add(Integer.valueOf(iIntValue3));
            }
        }
        f156210y = x0(arrayList, "localFlag");
        arrayList.clear();
        Iterator it7 = F.iterator();
        while (it7.hasNext()) {
            int iIntValue4 = ((Integer) it7.next()).intValue();
            if ((iIntValue4 & 2048) != 0 && (iIntValue4 & 32) != 0) {
                arrayList.add(Integer.valueOf(iIntValue4));
            }
        }
        B = x0(arrayList, "localFlag");
        arrayList.clear();
        Iterator it8 = G.iterator();
        while (it8.hasNext()) {
            int iIntValue5 = ((Integer) it8.next()).intValue();
            if ((iIntValue5 & 8) != 0) {
                arrayList.add(Integer.valueOf(iIntValue5));
            }
        }
        String strX03 = x0(arrayList, "sourceType");
        f156208w = strX03;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "auto optimalize sql %s", strX03);
        arrayList.clear();
        Iterator it9 = G.iterator();
        while (it9.hasNext()) {
            int iIntValue6 = ((Integer) it9.next()).intValue();
            if ((iIntValue6 & 2) != 0) {
                arrayList.add(Integer.valueOf(iIntValue6));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "auto optimalize sql %s", x0(arrayList, "sourceType"));
        arrayList.clear();
        Iterator it10 = G.iterator();
        while (it10.hasNext()) {
            int iIntValue7 = ((Integer) it10.next()).intValue();
            if ((iIntValue7 & 4) != 0) {
                arrayList.add(Integer.valueOf(iIntValue7));
            }
        }
        String strX04 = x0(arrayList, "sourceType");
        f156207v = strX04;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "auto optimalize sql %s", strX04);
        arrayList.clear();
        Iterator it11 = F.iterator();
        while (it11.hasNext()) {
            int iIntValue8 = ((Integer) it11.next()).intValue();
            if ((iIntValue8 & 256) != 0) {
                arrayList.add(Integer.valueOf(iIntValue8));
            }
        }
        f156211z = G0(arrayList, "localFlag", true);
        arrayList.clear();
        Iterator it12 = G.iterator();
        while (it12.hasNext()) {
            int iIntValue9 = ((Integer) it12.next()).intValue();
            if ((iIntValue9 & 16) != 0) {
                arrayList.add(Integer.valueOf(iIntValue9));
            }
        }
        A = x0(arrayList, "sourceType");
        arrayList.clear();
        Iterator it13 = G.iterator();
        while (it13.hasNext()) {
            int iIntValue10 = ((Integer) it13.next()).intValue();
            if ((iIntValue10 & 64) != 0) {
                arrayList.add(Integer.valueOf(iIntValue10));
            }
        }
        f156209x = x0(arrayList, "sourceType");
        arrayList.clear();
        Iterator it14 = F.iterator();
        while (it14.hasNext()) {
            int iIntValue11 = ((Integer) it14.next()).intValue();
            if ((iIntValue11 & 512) != 0) {
                arrayList.add(Integer.valueOf(iIntValue11));
            }
        }
        f156205t = x0(arrayList, "localFlag");
    }

    public a2(k2 k2Var) {
        boolean z16;
        int i16;
        super(k2Var, SnsInfo.info, na.TABLE_NAME, f156198m);
        this.f156214f = " from SnsInfo".toLowerCase();
        this.f156215g = new c2(this);
        this.f156212d = k2Var;
        SnsMethodCalculate.markStartTimeMs("tryAddDBCol", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorA = k2Var.a("PRAGMA table_info( SnsInfo )", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z17 = false;
        while (cursorA.moveToNext()) {
            if (columnIndex >= 0 && na.COL_SERVEREXTFLAG.equalsIgnoreCase(cursorA.getString(columnIndex))) {
                z17 = true;
            }
        }
        cursorA.close();
        long jB = k2Var.b(Thread.currentThread().getId());
        if (!z17) {
            k2Var.i(na.TABLE_NAME, "Alter table SnsInfo add serverExtFlag INT DEFAULT 0");
        }
        k2Var.h(jB);
        SnsMethodCalculate.markEndTimeMs("tryAddDBCol", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_init_delete_invalid_snsid, true);
        k2 k2Var2 = this.f156212d;
        if (zNa) {
            SnsMethodCalculate.markStartTimeMs("deleteInvalidSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "deleteInvalidSnsId result:%d", Integer.valueOf(k2Var2.delete(na.TABLE_NAME, "snsId=?", new String[]{"9223372036854775807"})));
            SnsMethodCalculate.markEndTimeMs("deleteInvalidSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        Cursor cursorA2 = k2Var2.a("select count(*) from SnsInfo where snsId > 0;", null, 2);
        if (!cursorA2.moveToFirst() || (i16 = cursorA2.getInt(0)) <= 0) {
            cursorA2.close();
            SnsMethodCalculate.markEndTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "exsits snsId > 0  ,count is %d", Integer.valueOf(i16));
            cursorA2.close();
            SnsMethodCalculate.markEndTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            z16 = true;
        }
        boolean z18 = !z16;
        this.f156213e = z18;
        if (z18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "all sndId < 0 ,so optimalizeForSnsId", null);
        } else {
            f156200o = " order by SnsInfo.createTime desc ,case when snsId < 0 then 0 else 1 end ,  snsId desc";
            f156201p = " order by SnsInfo.createTime asc ,case when snsId < 0 then 0 else 1 end ,  snsId asc";
            f156202q = " order by SnsInfo.head desc ,SnsInfo.createTime desc ";
            f156203r = " order by SnsInfo.head desc ,case when snsId < 0 then 0 else 1 end ,  snsId desc";
        }
        if (x8.O(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_sns_sql_trace_switch, "0", true), 0) > 0) {
            xu4.f.f427809r = this.f156215g;
        }
    }

    public static String G0(List list, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("buildLimitString", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        StringBuilder sb6 = new StringBuilder("(");
        if (z16) {
            sb6.append(str + " not in (");
        } else {
            sb6.append(str + " in (");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append(it.next());
            if (it.hasNext()) {
                sb6.append(",");
            }
        }
        sb6.append("))");
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("buildLimitString", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return string;
    }

    public static ArrayList i3(List list) {
        SnsMethodCalculate.markStartTimeMs("getORIntRange", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        ArrayList arrayList = new ArrayList(list);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((Integer) it5.next()).intValue() | num.intValue()));
            }
            hashSet.addAll(new HashSet(arrayList3));
            hashSet.add(num);
        }
        hashSet.add(0);
        arrayList2.addAll(hashSet);
        SnsMethodCalculate.markEndTimeMs("getORIntRange", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return arrayList2;
    }

    public static String o2() {
        SnsMethodCalculate.markStartTimeMs("getCON_TIMELINE", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("isFilterLucky", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsLuckyCheckFilterEvent snsLuckyCheckFilterEvent = new SnsLuckyCheckFilterEvent();
        snsLuckyCheckFilterEvent.e();
        snsLuckyCheckFilterEvent.f52163g.getClass();
        SnsMethodCalculate.markEndTimeMs("isFilterLucky", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getCON_TIMELINE", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return " (sourceType & 2 != 0 ) ";
    }

    public static String x0(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("buildLimitString", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String strG0 = G0(list, str, false);
        SnsMethodCalculate.markEndTimeMs("buildLimitString", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return strG0;
    }

    public void A5() {
        SnsMethodCalculate.markStartTimeMs("updateFilterTimeLineAll", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        o2();
        s5(" where  (sourceType & 2 != 0 )  AND  (snsId != 0  ) ");
        SnsMethodCalculate.markEndTimeMs("updateFilterTimeLineAll", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public final String C3() {
        SnsMethodCalculate.markStartTimeMs("getTimeLineSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        o2();
        SnsMethodCalculate.markEndTimeMs("getTimeLineSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
    }

    public void C5(String str) {
        SnsMethodCalculate.markStartTimeMs("updateFilterTimeLineBelow", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (!y4(str)) {
            SnsMethodCalculate.markEndTimeMs("updateFilterTimeLineBelow", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return;
        }
        o2();
        s5(" where " + c2(str) + " and  (sourceType & 2 != 0 )  and  (snsId != 0  ) ");
        SnsMethodCalculate.markEndTimeMs("updateFilterTimeLineBelow", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public Cursor D2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getCursorByUserSearch", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str3 = "select *,rowid from SnsInfo  WHERE " + A;
        if (y4(str)) {
            str3 = str3 + " AND " + i2(str);
        }
        if (y4(str2)) {
            str3 = str3 + " AND " + X1(str2);
        }
        Cursor cursorJ = this.f156212d.j(str3 + f156202q, null);
        SnsMethodCalculate.markEndTimeMs("getCursorByUserSearch", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return cursorJ;
    }

    public int F3(int i16, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getUserCountWithLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getCheckUserDataCountSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str2 = "select snsId from SnsInfo " + R0(str, z16) + " AND type in ( 1,2 , 3 , 4 , 18 , 5 , 12 , 9 , 14 , 15 , 13 , 21 , 25 , 26,28,29,30 , 34,45,43,38,53,33,37,36,39,41,42,47,48,44,46,51,52,101,50,54,55,56,59,58) and  (snsId != 0  )  limit " + i16;
        SnsMethodCalculate.markEndTimeMs("getCheckUserDataCountSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorJ = this.f156212d.j(str2, null);
        int count = cursorJ.getCount();
        cursorJ.close();
        SnsMethodCalculate.markEndTimeMs("getUserCountWithLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return count;
    }

    public int F4(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("set", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return -1;
        }
        int iC = (int) this.f156212d.c(na.TABLE_NAME, "", snsInfo.convertTo());
        SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return iC;
    }

    public SnsInfo G1(int i16) {
        SnsMethodCalculate.markStartTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsInfo snsInfo = new SnsInfo();
        Cursor cursorA = this.f156212d.a("select *,rowid from SnsInfo  where SnsInfo.rowid=" + i16, null, 2);
        if (cursorA.moveToFirst()) {
            snsInfo.convertFrom(cursorA);
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return snsInfo;
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorage", "getByLocalId localId:%d find SnsInfo: null ", Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return null;
    }

    public boolean G4(long j16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        ContentValues contentValuesConvertTo = snsInfo.convertTo();
        contentValuesConvertTo.remove("rowid");
        int iE = this.f156212d.e(na.TABLE_NAME, contentValuesConvertTo, "snsId=?", new String[]{"" + j16});
        cy3.e.f206849a.k(snsInfo, true);
        boolean z16 = iE > 0;
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    public Cursor H2(String str, String str2, String str3) {
        String string;
        SnsMethodCalculate.markStartTimeMs("getCursorByWsFoldDetailSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getFullWsFoldSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getFullWsFoldSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (x8.K0(str)) {
            string = "select *,rowid from SnsInfo  where  (sourceType & 128 != 0 ) ";
        } else {
            StringBuilder sb6 = new StringBuilder("select *,rowid from SnsInfo  where  (sourceType & 128 != 0 )  AND SnsInfo.userName=\"");
            x8.n(str);
            sb6.append(str);
            sb6.append("\"");
            string = sb6.toString();
        }
        if (str2 == null || !str2.equals("")) {
            string = string + " AND " + i2(str2);
        }
        if (y4(str3)) {
            string = string + " AND " + X1(str3);
        }
        Cursor cursorJ = this.f156212d.j(string + " " + f156200o, null);
        SnsMethodCalculate.markEndTimeMs("getCursorByWsFoldDetailSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return cursorJ;
    }

    public final String I3(boolean z16, String str, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("getUserMediaSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        StringBuilder sb6 = new StringBuilder("select *,rowid from SnsInfo ");
        SnsMethodCalculate.markStartTimeMs("conAlbumWhere", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str2 = " WHERE " + f156209x;
        SnsMethodCalculate.markEndTimeMs("conAlbumWhere", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        sb6.append(str2);
        String str3 = sb6.toString() + " AND type in ( 1 , 54 , 15)";
        SnsMethodCalculate.markEndTimeMs("getUserMediaSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return str3;
    }

    public SnsInfo J1(String str) {
        SnsMethodCalculate.markStartTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (r2.g(str)) {
            SnsInfo snsInfoG1 = G1(r2.m(str));
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return snsInfoG1;
        }
        AdSnsInfo adSnsInfoS0 = l4.Ba().S0(r2.m(str));
        if (adSnsInfoS0 == null) {
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return null;
        }
        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoS0.convertToSnsInfo();
        SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return snsInfoConvertToSnsInfo;
    }

    public int J2(String str, String str2) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("getFeedsGapCount", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        o2();
        if (y4(str)) {
            str3 = "select snsId from SnsInfo  where  (sourceType & 2 != 0 )  AND " + c2(str);
        } else {
            str3 = "select snsId from SnsInfo  where  (sourceType & 2 != 0 ) ";
        }
        if (y4(str2)) {
            str3 = str3 + " AND " + M1(str2);
        }
        int count = this.f156212d.j(str3 + f156200o, null).getCount();
        SnsMethodCalculate.markEndTimeMs("getFeedsGapCount", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return count;
    }

    public SnsInfo K1(String str) {
        Cursor cursorK;
        SnsMethodCalculate.markStartTimeMs("getByServerStrId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsInfo snsInfo = new SnsInfo();
        if (this.f156213e) {
            k2 k2Var = this.f156212d;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(z4("" + str));
            sb6.append("");
            cursorK = k2Var.k(na.TABLE_NAME, null, "snsId=?", new String[]{sb6.toString()}, null, null, null, 2);
        } else {
            cursorK = this.f156212d.k(na.TABLE_NAME, null, "stringSeq=?", new String[]{"" + str}, null, null, null, 2);
        }
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            SnsMethodCalculate.markEndTimeMs("getByServerStrId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return null;
        }
        snsInfo.convertFrom(cursorK);
        cursorK.close();
        SnsMethodCalculate.markEndTimeMs("getByServerStrId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return snsInfo;
    }

    public final String M1(String str) {
        SnsMethodCalculate.markStartTimeMs("getCDAboveExcudeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getCDAboveExcudeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return " ";
        }
        if (this.f156213e) {
            StringBuilder sb6 = new StringBuilder(" (snsId > ");
            x8.n(str);
            sb6.append(z4(str));
            sb6.append(" ) ");
            String string = sb6.toString();
            SnsMethodCalculate.markEndTimeMs("getCDAboveExcudeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return string;
        }
        StringBuilder sb7 = new StringBuilder(" (stringSeq >\"");
        x8.n(str);
        sb7.append(str);
        sb7.append("\"  ) ");
        String string2 = sb7.toString();
        SnsMethodCalculate.markEndTimeMs("getCDAboveExcudeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return string2;
    }

    public int N2(String str) {
        String str2;
        int i16;
        SnsMethodCalculate.markStartTimeMs("getLastTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        C3();
        if (y4(str)) {
            str2 = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND " + X1(str);
        } else {
            str2 = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
        }
        String str3 = (str2 + " AND  (snsId != 0 ) ") + f156201p + " limit 1";
        Cursor cursorA = this.f156212d.a(str3, null, 2);
        if (cursorA.moveToFirst()) {
            SnsInfo snsInfo = new SnsInfo();
            snsInfo.convertFrom(cursorA);
            i16 = snsInfo.field_createTime;
        } else {
            i16 = 0;
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "getLastTime " + str3 + " createtime " + i16, null);
        SnsMethodCalculate.markEndTimeMs("getLastTime", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return i16;
    }

    public void O0(long j16, long j17, String str, CancellationSignal cancellationSignal) {
        String str2;
        int iExecuteUpdateDelete;
        com.tencent.wcdb.support.CancellationSignal cancellationSignal2;
        int i16;
        int iExecuteUpdateDelete2;
        SnsMethodCalculate.markStartTimeMs("cleanDbExpireExcludeSelf", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str != null) {
            str2 = "DELETE FROM SnsInfo WHERE rowid IN (SELECT rowid FROM SnsInfo WHERE createTime < " + j16 + " AND userName != '" + str + "' LIMIT " + j17 + " OFFSET 20)";
        } else {
            str2 = "DELETE FROM SnsInfo WHERE rowid IN (SELECT rowid FROM SnsInfo WHERE createTime < " + j16 + " LIMIT " + j17 + ")";
        }
        k2 k2Var = this.f156212d;
        k2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getInnerDB", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        SnsMethodCalculate.markEndTimeMs("getInnerDB", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        ht4.i0 i0Var = k2Var.f156312a;
        if (i0Var instanceof xu4.a0) {
            SQLiteStatement sQLiteStatementCompileStatement = ((xu4.a0) i0Var).r().compileStatement(str2);
            if (cancellationSignal != null) {
                try {
                    cancellationSignal2 = new com.tencent.wcdb.support.CancellationSignal();
                    cancellationSignal.setOnCancelListener(new a2$$a(cancellationSignal2));
                    cancellationSignal.throwIfCanceled();
                    i16 = 0;
                } catch (Throwable th6) {
                    if (sQLiteStatementCompileStatement != null) {
                        try {
                            sQLiteStatementCompileStatement.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("cleanDbExpireExcludeSelf", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    throw th6;
                }
            } else {
                i16 = 0;
                cancellationSignal2 = null;
            }
            do {
                i16++;
                iExecuteUpdateDelete2 = sQLiteStatementCompileStatement.executeUpdateDelete(cancellationSignal2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "cleanSnsTablesByTimeLimit cleanDbExpire, %s, count:%s, limitCount:%s", Integer.valueOf(i16), Integer.valueOf(iExecuteUpdateDelete2), Long.valueOf(j17));
            } while (iExecuteUpdateDelete2 > 0);
            sQLiteStatementCompileStatement.close();
        } else if (i0Var instanceof xu4.z) {
            com.tencent.wcdb.compat.SQLiteStatement sQLiteStatementCompileStatement2 = ((xu4.z) i0Var).f427856a.compileStatement(str2);
            int i17 = 0;
            do {
                i17++;
                try {
                    iExecuteUpdateDelete = sQLiteStatementCompileStatement2.executeUpdateDelete(cancellationSignal);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "cleanSnsTablesByTimeLimit cleanDbExpire, %s, count:%s, limitCount:%s", Integer.valueOf(i17), Integer.valueOf(iExecuteUpdateDelete), Long.valueOf(j17));
                } catch (Throwable th8) {
                    if (sQLiteStatementCompileStatement2 != null) {
                        try {
                            sQLiteStatementCompileStatement2.close();
                        } catch (Throwable th9) {
                            th8.addSuppressed(th9);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("cleanDbExpireExcludeSelf", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    throw th8;
                }
            } while (iExecuteUpdateDelete > 0);
            sQLiteStatementCompileStatement2.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "cleanSnsTablesByTimeLimit cleanDbExpire vacuumResult:" + k2Var.i(na.TABLE_NAME, "VACUUM"), null);
        SnsMethodCalculate.markEndTimeMs("cleanDbExpireExcludeSelf", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public long P3(long j16, int i16, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getUserMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long jW2 = W2(X3(false, str, z16, false), j16, i16, false);
        SnsMethodCalculate.markEndTimeMs("getUserMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return jW2;
    }

    public int Q4(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("updateByLocal", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        ContentValues contentValuesConvertTo = snsInfo.convertTo();
        contentValuesConvertTo.remove("rowid");
        int iE = this.f156212d.e(na.TABLE_NAME, contentValuesConvertTo, "rowid=?", new String[]{"" + i16});
        cy3.e.f206849a.k(snsInfo, false);
        SnsMethodCalculate.markEndTimeMs("updateByLocal", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return iE;
    }

    public final String R0(String str, boolean z16) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("conUserWhere", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (z16) {
            str2 = " WHERE " + f156207v;
        } else {
            StringBuilder sb6 = new StringBuilder(" WHERE SnsInfo.userName=\"");
            x8.n(str);
            sb6.append(str);
            sb6.append("\"");
            str2 = sb6.toString() + " AND " + f156208w;
        }
        SnsMethodCalculate.markEndTimeMs("conUserWhere", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return str2;
    }

    public boolean S0(int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsInfoStorage", "deleteByLocalId localId:%s", Integer.valueOf(i16));
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(i16);
        boolean z16 = this.f156212d.delete(na.TABLE_NAME, "rowid=?", new String[]{sb6.toString()}) > 0;
        SnsMethodCalculate.markEndTimeMs("deleteByLocalId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    public final long W2(String str, long j16, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (j16 != 0) {
            str = str + " AND SnsInfo.stringSeq < '" + pw3.x0.B(pw3.x0.t0(j16)) + "'";
        }
        if (z16) {
            str = str + " AND  (snsId != 0 ) ";
        }
        Cursor cursorJ = this.f156212d.j((str + f156200o) + " limit " + i16, null);
        if (!cursorJ.moveToLast()) {
            cursorJ.close();
            SnsMethodCalculate.markEndTimeMs("getMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return 0L;
        }
        SnsInfo snsInfo = new SnsInfo();
        snsInfo.convertFrom(cursorJ);
        cursorJ.close();
        long j17 = snsInfo.field_snsId;
        SnsMethodCalculate.markEndTimeMs("getMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return j17;
    }

    public final String X1(String str) {
        SnsMethodCalculate.markStartTimeMs("getCDAboveIncludeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getCDAboveIncludeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return " ";
        }
        if (this.f156213e) {
            StringBuilder sb6 = new StringBuilder(" (snsId >= ");
            x8.n(str);
            sb6.append(z4(str));
            sb6.append(" ) ");
            String string = sb6.toString();
            SnsMethodCalculate.markEndTimeMs("getCDAboveIncludeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return string;
        }
        StringBuilder sb7 = new StringBuilder(" (stringSeq >=\"");
        x8.n(str);
        sb7.append(str);
        sb7.append("\"  ) ");
        String string2 = sb7.toString();
        SnsMethodCalculate.markEndTimeMs("getCDAboveIncludeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return string2;
    }

    public final String X3(boolean z16, String str, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("getUserSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str2 = ((z18 ? "select count(*) from SnsInfo " : "select *,rowid from SnsInfo ") + R0(str, z17)) + " AND type in ( 1,2 , 3 , 4 , 18 , 5 , 12 , 9 , 14 , 15 , 13 , 21 , 25 , 26,28,29,30 , 34,45,43,38,53,33,37,36,39,41,42,47,48,44,46,51,52,101,50,54,55,56,59,58)";
        SnsMethodCalculate.markEndTimeMs("getUserSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return str2;
    }

    public final void b6(String str, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateFilterUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        this.f156212d.i(na.TABLE_NAME, "UPDATE SnsInfo SET sourceType = sourceType & " + (~(z16 ? 4 : 8)) + str2);
        SnsMethodCalculate.markEndTimeMs("updateFilterUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public final String c2(String str) {
        SnsMethodCalculate.markStartTimeMs("getCDBelowExculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getCDBelowExculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return " ";
        }
        if (this.f156213e) {
            StringBuilder sb6 = new StringBuilder(" (snsId < ");
            x8.n(str);
            sb6.append(z4(str));
            sb6.append(" ) ");
            String string = sb6.toString();
            SnsMethodCalculate.markEndTimeMs("getCDBelowExculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return string;
        }
        StringBuilder sb7 = new StringBuilder(" (stringSeq <\"");
        x8.n(str);
        sb7.append(str);
        sb7.append("\"  ) ");
        String string2 = sb7.toString();
        SnsMethodCalculate.markEndTimeMs("getCDBelowExculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return string2;
    }

    public Boolean d1(String str) {
        SnsMethodCalculate.markStartTimeMs("deleteByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsInfoStorage", "deleteByUserName userName:%s", str);
        StringBuilder sb6 = new StringBuilder("DELETE FROM SnsInfo where SnsInfo.userName=\"");
        x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        Boolean boolValueOf = Boolean.valueOf(this.f156212d.i(na.TABLE_NAME, sb6.toString()));
        SnsMethodCalculate.markEndTimeMs("deleteByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return boolValueOf;
    }

    public void d6(String str, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateFilterUserNameAbove", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str3 = R0(str, z16) + " AND  (snsId != 0  ) ";
        if (y4(str2)) {
            str3 = str3 + " AND " + M1(str2);
        }
        b6(str, z16, str3);
        SnsMethodCalculate.markEndTimeMs("updateFilterUserNameAbove", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    @Override // ht4.l0
    public boolean delete(long j16) {
        SnsMethodCalculate.markStartTimeMs("delete", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsInfoStorage", "delete snsId:%s", Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z16 = this.f156212d.delete(na.TABLE_NAME, "snsId=?", new String[]{sb6.toString()}) > 0;
        SnsMethodCalculate.markEndTimeMs("delete", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    public SnsInfo e1(long j16) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsInfo snsInfo = new SnsInfo();
        Cursor cursorA = this.f156212d.a("select *,rowid from SnsInfo  where SnsInfo.snsId=" + j16 + " limit 1", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return null;
        }
        snsInfo.convertFrom(cursorA);
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return snsInfo;
    }

    public boolean e4(long j16) {
        SnsMethodCalculate.markStartTimeMs("isSnsIdExist", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorJ = this.f156212d.j("select *,rowid from SnsInfo  where SnsInfo.snsId=" + j16, null);
        int count = cursorJ.getCount();
        cursorJ.close();
        boolean z16 = count > 0;
        SnsMethodCalculate.markEndTimeMs("isSnsIdExist", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    public void e6(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateFilterUserNameAll", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        b6(str, z16, R0(str, z16) + " AND  (snsId != 0  ) ");
        SnsMethodCalculate.markEndTimeMs("updateFilterUserNameAll", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public SnsInfo g1(String str) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (r2.g(str)) {
            SnsInfo snsInfoE1 = e1(r2.n(str));
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return snsInfoE1;
        }
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(r2.n(str));
        if (adSnsInfoX0 == null) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return null;
        }
        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return snsInfoConvertToSnsInfo;
    }

    public final String i2(String str) {
        SnsMethodCalculate.markStartTimeMs("getCDBelowInculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("getCDBelowInculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return " ";
        }
        if (this.f156213e) {
            StringBuilder sb6 = new StringBuilder(" (snsId <= ");
            x8.n(str);
            sb6.append(z4(str));
            sb6.append(" ) ");
            String string = sb6.toString();
            SnsMethodCalculate.markEndTimeMs("getCDBelowInculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return string;
        }
        StringBuilder sb7 = new StringBuilder(" (stringSeq <=\"");
        x8.n(str);
        sb7.append(str);
        sb7.append("\"  ) ");
        String string2 = sb7.toString();
        SnsMethodCalculate.markEndTimeMs("getCDBelowInculdeSeq", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return string2;
    }

    public long k3() {
        SnsMethodCalculate.markStartTimeMs("getSnsTableCount", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorA = this.f156212d.a("select count(*) from SnsInfo", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "sns table count %d passed %d", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getSnsTableCount", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return j16;
    }

    public Cursor m1(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getAdCursorForTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        StringBuilder sb6 = new StringBuilder();
        String str2 = f156199n;
        sb6.append(str2);
        sb6.append(" from SnsInfo where ");
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        o2();
        sb7.append(" (sourceType & 2 != 0 ) ");
        String string2 = sb7.toString();
        if (y4(str)) {
            string2 = string2 + " AND " + X1(str);
        }
        Cursor cursorJ = this.f156212d.j(((((string2 + " AND createTime >= " + i16) + " UNION ") + str2 + " from AdSnsInfo where createTime > " + i16 + " and " + f156211z) + f156200o) + " limit " + i17, null);
        SnsMethodCalculate.markEndTimeMs("getAdCursorForTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return cursorJ;
    }

    public long m3(long j16, int i16, boolean z16) {
        String str;
        SnsMethodCalculate.markStartTimeMs("getTimeLineMaxSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        C3();
        SnsMethodCalculate.markStartTimeMs("getMaxSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long j17 = 0;
        if (j16 != 0) {
            str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND SnsInfo.stringSeq > '" + pw3.x0.B(pw3.x0.t0(j16)) + "'";
        } else {
            str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
        }
        if (z16) {
            str = str + " AND  (snsId != 0 ) ";
        }
        Cursor cursorJ = this.f156212d.j((str + f156200o) + " limit " + i16, null);
        if (cursorJ.moveToFirst()) {
            SnsInfo snsInfo = new SnsInfo();
            snsInfo.convertFrom(cursorJ);
            cursorJ.close();
            j17 = snsInfo.field_snsId;
            SnsMethodCalculate.markEndTimeMs("getMaxSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        } else {
            cursorJ.close();
            SnsMethodCalculate.markEndTimeMs("getMaxSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        }
        SnsMethodCalculate.markEndTimeMs("getTimeLineMaxSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return j17;
    }

    public long p3(long j16, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getTimeLineMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        C3();
        long jW2 = W2("select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ", j16, i16, z16);
        SnsMethodCalculate.markEndTimeMs("getTimeLineMinSeqByLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return jW2;
    }

    public void q6(String str, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateFilterUserNameBelow", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String str3 = R0(str, z16) + " AND  (snsId != 0  ) ";
        if (y4(str2)) {
            str3 = str3 + " AND " + c2(str2);
        }
        b6(str, z16, str3);
        SnsMethodCalculate.markEndTimeMs("updateFilterUserNameBelow", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:102|103|(2:124|104)|114|127|115|116|119|120) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x021a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x021b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdHelper", "there is something wrong in removeConsecutiveAd: " + android.util.Log.getStackTraceString(r0), null);
        pw3.d0.a("filter_ad_exp", "", 0, 0, "");
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs("queryAgain", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        r2 = r3.j(r2, null);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("queryAgain", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("removeConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor r1(java.lang.String r29, java.lang.String r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.a2.r1(java.lang.String, java.lang.String, int, int):android.database.Cursor");
    }

    @Override // ht4.l0
    public /* bridge */ /* synthetic */ boolean replace(ht4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        boolean zS4 = s4((SnsInfo) f0Var);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return zS4;
    }

    public boolean s4(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (snsInfo.isAd()) {
            boolean zReplace = l4.Ba().replace(snsInfo.getAdSnsInfo());
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return zReplace;
        }
        boolean z16 = this.f156212d.d(na.TABLE_NAME, "", snsInfo.convertTo()) > 0;
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    public final void s5(String str) {
        SnsMethodCalculate.markStartTimeMs("updateFilterTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        this.f156212d.i(na.TABLE_NAME, "UPDATE SnsInfo SET sourceType = sourceType & -3" + str);
        SnsMethodCalculate.markEndTimeMs("updateFilterTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public boolean t4(long j16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (e4(j16)) {
            boolean zG4 = G4(j16, snsInfo);
            SnsMethodCalculate.markEndTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return zG4;
        }
        boolean z16 = F4(snsInfo) != -1;
        SnsMethodCalculate.markEndTimeMs("replaceUserBySnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return z16;
    }

    @Override // ht4.l0
    public /* bridge */ /* synthetic */ boolean update(long j16, ht4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        boolean zG4 = G4(j16, (SnsInfo) f0Var);
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return zG4;
    }

    public ArrayList v1() {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getAllNeedResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        ArrayList arrayList = new ArrayList();
        Cursor cursorK = this.f156212d.k(na.TABLE_NAME, new String[]{"*", "rowid"}, "createTime >=? AND " + f156210y, new String[]{String.valueOf(((int) (System.currentTimeMillis() / 1000)) - 172800)}, null, null, "createTime ASC", 2);
        while (cursorK.moveToNext()) {
            try {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorK);
                if (snsInfo.localid != -1 && snsInfo.getUserName().equals(nt0.w1.s())) {
                    SnsMethodCalculate.markStartTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    LinkedList linkedList = (timeLine == null || (r50Var = timeLine.ContentObj) == null) ? null : r50Var.f408750h;
                    boolean z16 = true;
                    boolean z17 = false;
                    if (linkedList == null || linkedList.isEmpty()) {
                        SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                    } else {
                        if (((q84) linkedList.get(0)).f408100e != 8) {
                            z16 = false;
                        }
                        SnsMethodCalculate.markEndTimeMs("checkSnsInfoIsFakeVideo", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                        z17 = z16;
                    }
                    if (!z17) {
                        arrayList.add(Long.valueOf(snsInfo.localid));
                        snsInfo.getLocalid();
                    }
                }
            } catch (Throwable th6) {
                cursorK.close();
                SnsMethodCalculate.markEndTimeMs("getAllNeedResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                throw th6;
            }
        }
        cursorK.close();
        arrayList.size();
        SnsMethodCalculate.markEndTimeMs("getAllNeedResendSns", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return arrayList;
    }

    public final Cursor v2(boolean z16, String str, int i16, boolean z17, String str2, int i17, int i18) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        String strX3 = X3(z16, str, z17, false);
        if (y4(str2)) {
            strX3 = strX3 + " AND " + X1(str2);
        }
        if (i17 != i18) {
            strX3 = (strX3 + " AND createTime <=  " + i18) + " AND createTime >=  " + i17;
        }
        if (z17) {
            str3 = strX3 + f156202q;
        } else {
            str3 = strX3 + f156203r;
        }
        if (i16 > 0) {
            str3 = str3 + " LIMIT " + i16;
        }
        Cursor cursorJ = this.f156212d.j(str3, null);
        SnsMethodCalculate.markEndTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return cursorJ;
    }

    public void v5(String str) {
        SnsMethodCalculate.markStartTimeMs("updateFilterTimeLineAbove", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (!y4(str)) {
            SnsMethodCalculate.markEndTimeMs("updateFilterTimeLineAbove", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return;
        }
        o2();
        s5(" where " + M1(str) + " and  (sourceType & 2 != 0 )  and  (snsId != 0  ) ");
        SnsMethodCalculate.markEndTimeMs("updateFilterTimeLineAbove", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
    }

    public final boolean y4(String str) {
        SnsMethodCalculate.markStartTimeMs("seqAvailable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (str == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("seqAvailable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("seqAvailable", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return true;
    }

    public long z4(String str) {
        SnsMethodCalculate.markStartTimeMs("seqToSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        long jLongValue = new BigInteger(str).longValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorage", "seq %s to snsId %d ", str, Long.valueOf(jLongValue));
        SnsMethodCalculate.markEndTimeMs("seqToSnsId", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        return jLongValue;
    }
}
