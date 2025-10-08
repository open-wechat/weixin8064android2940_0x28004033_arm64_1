package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import gl.ea;

/* loaded from: classes4.dex */
public class r1 extends ht4.l0 implements cw3.d0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f156380f = {ht4.l0.getCreateSQLs(q1.T, "SnsComment")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156381d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f156382e;

    public r1(ht4.i0 i0Var) {
        super(i0Var, q1.T, "SnsComment", ea.f249217x);
        this.f156382e = false;
        this.f156381d = i0Var;
    }

    public boolean G0(long j16, long j17, int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteComment", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        String str = i16 == 9 ? "(2)" : "";
        if (i16 == 10) {
            str = str + "(8,16)";
        }
        boolean zI = this.f156381d.i("SnsComment", "delete from SnsComment where snsID = " + j16 + " and commentSvrID = " + j17 + " and type in " + str);
        SnsMethodCalculate.markEndTimeMs("deleteComment", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return zI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int G1(int r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = "1"
            java.lang.String r1 = ""
            java.lang.String r2 = "getUnreadCountWithRelevanceType"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.SnsCommentStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.String r4 = " select count(*) from SnsComment where isRead = ? and ( isSilence != ? or isReminding = ? ) and msgRelevanceType = ?"
            r5 = 0
            r6 = 0
            ht4.i0 r7 = r10.f156381d     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r8 = 4
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r9 = "0"
            r8[r5] = r9     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r9 = 1
            r8[r9] = r0     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r9 = 2
            r8[r9] = r0     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r0.append(r11)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r11 = r0.toString()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r0 = 3
            r8[r0] = r11     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            android.database.Cursor r11 = r7.a(r4, r8, r9)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            if (r11 != 0) goto L3c
            if (r11 == 0) goto L38
            r11.close()
        L38:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        L3c:
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L61
            if (r0 == 0) goto L47
            int r0 = r11.getInt(r5)     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L61
            r5 = r0
        L47:
            r11.close()
            goto L5d
        L4b:
            r0 = move-exception
            goto L51
        L4d:
            r0 = move-exception
            goto L63
        L4f:
            r0 = move-exception
            r11 = r6
        L51:
            java.lang.String r1 = "MicroMsg.SnsCommentStorage"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L61
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r6)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L5d
            goto L47
        L5d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        L61:
            r0 = move-exception
            r6 = r11
        L63:
            if (r6 == 0) goto L68
            r6.close()
        L68:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.r1.G1(int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int J1(int r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "getUnreadUnSilenceCountWithRelevanceType"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.storage.SnsCommentStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = " select count(*) from SnsComment where isRead = ? and isSilence != ? and msgRelevanceType = ?"
            r4 = 0
            r5 = 0
            ht4.i0 r6 = r10.f156381d     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r7 = 3
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.String r8 = "0"
            r7[r5] = r8     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.String r8 = "1"
            r9 = 1
            r7[r9] = r8     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r8.append(r11)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.String r11 = r8.toString()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r0 = 2
            r7[r0] = r11     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            android.database.Cursor r11 = r6.a(r3, r7, r0)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            if (r11 != 0) goto L39
            if (r11 == 0) goto L35
            r11.close()
        L35:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        L39:
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L5e
            if (r0 == 0) goto L44
            int r0 = r11.getInt(r5)     // Catch: java.lang.Exception -> L48 java.lang.Throwable -> L5e
            r5 = r0
        L44:
            r11.close()
            goto L5a
        L48:
            r0 = move-exception
            goto L4e
        L4a:
            r0 = move-exception
            goto L60
        L4c:
            r0 = move-exception
            r11 = r4
        L4e:
            java.lang.String r3 = "MicroMsg.SnsCommentStorage"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r4)     // Catch: java.lang.Throwable -> L5e
            if (r11 == 0) goto L5a
            goto L44
        L5a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        L5e:
            r0 = move-exception
            r4 = r11
        L60:
            if (r4 == 0) goto L65
            r4.close()
        L65:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.r1.J1(int):int");
    }

    public boolean K1(long j16, String str, int i16, String str2) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("isExistComment", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        if (x8.K0(str2)) {
            str3 = "select count(*) from SnsComment where snsID = " + j16 + " and createTime = " + i16 + " and talker = '" + str + "'";
        } else {
            str3 = "select count(*) from SnsComment where snsID = " + j16 + " and clientId = '" + str2 + "'";
        }
        Cursor cursorRawQuery = rawQuery(str3, new String[0]);
        if (cursorRawQuery == null) {
            SnsMethodCalculate.markEndTimeMs("isExistComment", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            return false;
        }
        cursorRawQuery.moveToFirst();
        int i17 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        boolean z16 = i17 > 0;
        SnsMethodCalculate.markEndTimeMs("isExistComment", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return z16;
    }

    public boolean M1(long j16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateIsSilence", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        String str = " update SnsComment set isSilence = " + (z16 ? 1 : 0) + ", isReminding = 1 where isSilence != " + (z16 ? 1 : 0) + " and  snsID = " + j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentStorage", "updateIsSilence " + str, null);
        boolean zI = this.f156381d.i("SnsComment", str);
        SnsMethodCalculate.markEndTimeMs("updateIsSilence", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return zI;
    }

    public q1 O0(long j16, long j17, int i16) throws Exception {
        SnsMethodCalculate.markStartTimeMs("getByCommentId", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        String str = i16 == 9 ? "(2)" : "";
        if (i16 == 10) {
            str = str + "(8,16)";
        }
        StringBuilder sb6 = new StringBuilder("select *, rowid from SnsComment where snsID = ");
        d1();
        sb6.append(j16);
        sb6.append(" and commentSvrID = ");
        sb6.append(j17);
        sb6.append(" and type in ");
        sb6.append(str);
        Cursor cursorRawQuery = rawQuery(sb6.toString(), new String[0]);
        q1 q1Var = null;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                q1Var = new q1();
                q1Var.convertFrom(cursorRawQuery);
            }
            cursorRawQuery.close();
        }
        SnsMethodCalculate.markEndTimeMs("getByCommentId", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return q1Var;
    }

    public int R0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        Cursor cursorRawQuery = rawQuery("select count(*) from SnsComment where isSend = " + (z16 ? 1 : 0) + "", new String[0]);
        if (cursorRawQuery == null) {
            SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            return 0;
        }
        cursorRawQuery.moveToFirst();
        int i16 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return i16;
    }

    public int S0() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("getNotifyCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        if (SnsMsgInteractionMgr.O6().booleanValue()) {
            int iJ1 = J1(1);
            SnsMethodCalculate.markEndTimeMs("getNotifyCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            return iJ1;
        }
        int iR1 = r1();
        SnsMethodCalculate.markEndTimeMs("getNotifyCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return iR1;
    }

    public boolean X1() {
        SnsMethodCalculate.markStartTimeMs("updateToRead", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        boolean zI = this.f156381d.i("SnsComment", " update SnsComment set isRead = 1, isReminding = 0 where isRead = 0");
        SnsMethodCalculate.markEndTimeMs("updateToRead", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return zI;
    }

    public final String d1() {
        SnsMethodCalculate.markStartTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        SnsMethodCalculate.markEndTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return "select *, rowid from SnsComment";
    }

    public Cursor e1() {
        SnsMethodCalculate.markStartTimeMs("getUnReadCursor", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        d1();
        Cursor cursorJ = this.f156381d.j("select *, rowid from SnsComment where isRead = ?  and isSilence != ?  order by createTime desc", new String[]{"0", "1"});
        SnsMethodCalculate.markEndTimeMs("getUnReadCursor", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return cursorJ;
    }

    public Cursor g1(int i16) {
        SnsMethodCalculate.markStartTimeMs("getUnReadCursorWithRelevanceType", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        d1();
        Cursor cursorJ = this.f156381d.j("select *, rowid from SnsComment where isRead = ? and ( isSilence != ? or isReminding = ? ) and msgRelevanceType = ?  order by createTime desc", new String[]{"0", "1", "1", "" + i16});
        SnsMethodCalculate.markEndTimeMs("getUnReadCursorWithRelevanceType", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return cursorJ;
    }

    public Cursor m1(int i16) {
        SnsMethodCalculate.markStartTimeMs("getUnReadUnSilenceCursorWithRelevanceType", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        d1();
        Cursor cursorJ = this.f156381d.j("select *, rowid from SnsComment where isRead = ?  and isSilence != ?  and msgRelevanceType = ?  order by createTime desc", new String[]{"0", "1", "" + i16});
        SnsMethodCalculate.markEndTimeMs("getUnReadUnSilenceCursorWithRelevanceType", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return cursorJ;
    }

    public int r1() {
        SnsMethodCalculate.markStartTimeMs("getUnreadCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        Cursor cursorA = this.f156381d.a(" select count(*) from SnsComment where isRead = ? and isSilence != ? ", new String[]{"0", "1"}, 2);
        if (cursorA == null) {
            SnsMethodCalculate.markEndTimeMs("getUnreadCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            return 0;
        }
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getUnreadCount", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int v1() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "1"
            java.lang.String r1 = "getUnreadCountWithAll"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.storage.SnsCommentStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = " select count(*) from SnsComment where isRead = ? and ( isSilence != ? or isReminding = ? )"
            r4 = 0
            r5 = 0
            ht4.i0 r6 = r9.f156381d     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r7 = 3
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r8 = "0"
            r7[r5] = r8     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r8 = 1
            r7[r8] = r0     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r8 = 2
            r7[r8] = r0     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            android.database.Cursor r0 = r6.a(r3, r7, r8)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r0 != 0) goto L2b
            if (r0 == 0) goto L27
            r0.close()
        L27:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        L2b:
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L50
            if (r3 == 0) goto L36
            int r3 = r0.getInt(r5)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L50
            r5 = r3
        L36:
            r0.close()
            goto L4c
        L3a:
            r3 = move-exception
            goto L40
        L3c:
            r3 = move-exception
            goto L52
        L3e:
            r3 = move-exception
            r0 = r4
        L40:
            java.lang.String r6 = "MicroMsg.SnsCommentStorage"
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L50
            com.tencent.mm.sdk.platformtools.m2.e(r6, r3, r4)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4c
            goto L36
        L4c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        L50:
            r3 = move-exception
            r4 = r0
        L52:
            if (r4 == 0) goto L57
            r4.close()
        L57:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.r1.v1():int");
    }

    public boolean x0(long j16) {
        SnsMethodCalculate.markStartTimeMs("deleteBySnsId", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        boolean zI = this.f156381d.i("SnsComment", "delete from SnsComment where snsID = " + j16);
        SnsMethodCalculate.markEndTimeMs("deleteBySnsId", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        return zI;
    }
}
