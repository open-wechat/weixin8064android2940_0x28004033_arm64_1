package com.tencent.mm.storage;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class w8 extends ht4.l0 implements un0.e {

    /* renamed from: f */
    public static final String[] f183872f = {ht4.l0.getCreateSQLs(un0.g.A, "NotifyMessageRecord")};

    /* renamed from: g */
    public static volatile boolean f183873g = false;

    /* renamed from: d */
    public final ht4.i0 f183874d;

    /* renamed from: e */
    public final boolean f183875e;

    public w8(ht4.i0 i0Var) {
        super(i0Var, un0.g.A, "NotifyMessageRecord", null);
        this.f183874d = i0Var;
        this.f183875e = pz4.l0.f331997a.a();
    }

    public String G0(i8 i8Var) {
        if (this.f183875e) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            List list = w55.j.f389080a;
            String strA = null;
            if (i8Var != null) {
                strA = ((w55.e) w55.j.f389081b).a(TextUtils.isEmpty(i8Var.j()) ? null : com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null), i8Var.getType(), context);
            }
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        return ql.a0.d(i8Var, new PString(), new PString(), new PInt(), false);
    }

    public int O0(String str, long j16, long j17) {
        String str2;
        StringBuilder sb6 = new StringBuilder("SELECT COUNT(*) FROM NotifyMessageRecord WHERE talker = '");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        String str3 = "";
        if (j16 > 0) {
            str2 = " AND createTime >= " + j16;
        } else {
            str2 = "";
        }
        sb6.append(str2);
        if (j17 > 0) {
            str3 = " AND createTime <= " + j17;
        }
        sb6.append(str3);
        Cursor cursorJ = this.f183874d.j(sb6.toString(), null);
        int i16 = cursorJ.moveToLast() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        return i16;
    }

    public Cursor R0(String str) {
        try {
            StringBuilder sb6 = new StringBuilder("SELECT WX_CONTACT.nickname, NOTIFY_RECORD.talker, COUNT(NOTIFY_RECORD.msgId) FROM NotifyMessageRecord AS NOTIFY_RECORD LEFT JOIN rcontact AS WX_CONTACT ON NOTIFY_RECORD.talker = WX_CONTACT.username WHERE NOTIFY_RECORD.talker != 'notifymessage'");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                sb6.append(" AND WX_CONTACT.nickname LIKE '%");
                sb6.append(str);
                sb6.append("%'");
            }
            if (this.f183875e) {
                sb6.append(" AND NOTIFY_RECORD.is_special_talker != 1");
            }
            sb6.append(" GROUP BY NOTIFY_RECORD.talker");
            Cursor cursorJ = this.f183874d.j(sb6.toString(), null);
            if (cursorJ != null) {
                cursorJ.moveToFirst();
                return cursorJ;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[getCursor] exception %s", e16.toString());
        }
        return null;
    }

    public String S0(i8 i8Var) {
        if (this.f183875e) {
            Map mapC = w55.j.c(i8Var);
            int type = i8Var.getType();
            String strA = type == 721420337 ? "offline_scan_result" : "";
            if (TextUtils.isEmpty(strA)) {
                strA = w55.j.a(type, mapC, false);
            }
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        Map mapC2 = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyMessageRecordStorage", "not template message, can't find username field from content", null);
            return null;
        }
        String str = (String) mapC2.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str != null ? str : "";
    }

    public boolean d1(i8 i8Var, String str) {
        un0.g gVar = new un0.g();
        gVar.field_msgId = i8Var.getMsgId();
        gVar.field_talker = i8Var.V0();
        if (this.f183875e) {
            w55.i.c(gVar, i8Var);
        }
        gVar.field_createTime = i8Var.getCreateTime();
        gVar.field_digest = str;
        return super.insert(gVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:35|37|68|38|(2:64|39)|(1:41)(1:48)|(1:50)|66|51|(1:53)(1:57)|(1:59)|(1:61)|62|63|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x004a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x004b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[getNotifyMessageRecordCount] exception %s", r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0045 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #1 {Exception -> 0x004a, blocks: (B:51:0x0036, B:53:0x0045), top: B:66:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0058 A[PHI: r2
  0x0058: PHI (r2v2 android.database.Cursor) = (r2v1 android.database.Cursor), (r2v5 android.database.Cursor) binds: [B:56:0x004b, B:52:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e1() {
        /*
            r7 = this;
            ht4.i0 r0 = r7.f183874d
            java.lang.String r1 = "MicroMsg.NotifyMessageRecordStorage"
            r2 = 0
            r3 = 0
            java.lang.String r4 = "notifymessage"
            com.tencent.mm.sdk.platformtools.x8.n(r4)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = "SELECT COUNT(*) FROM message WHERE talker = 'notifymessage'"
            android.database.Cursor r4 = r0.j(r4, r2)     // Catch: java.lang.Exception -> L21
            r4.moveToFirst()     // Catch: java.lang.Exception -> L1f
            boolean r5 = r4.moveToLast()     // Catch: java.lang.Exception -> L1f
            if (r5 == 0) goto L30
            int r5 = r4.getInt(r3)     // Catch: java.lang.Exception -> L1f
            goto L31
        L1f:
            r5 = move-exception
            goto L23
        L21:
            r5 = move-exception
            r4 = r2
        L23:
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "dz[getNotifyMessageCount] exception %s"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r6, r5)
        L30:
            r5 = r3
        L31:
            if (r4 == 0) goto L36
            r4.close()
        L36:
            java.lang.String r4 = "SELECT COUNT(*) FROM NotifyMessageRecord"
            android.database.Cursor r2 = r0.j(r4, r2)     // Catch: java.lang.Exception -> L4a
            r2.moveToFirst()     // Catch: java.lang.Exception -> L4a
            boolean r0 = r2.moveToLast()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L58
            int r0 = r2.getInt(r3)     // Catch: java.lang.Exception -> L4a
            goto L59
        L4a:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "dz[getNotifyMessageRecordCount] exception %s"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r4, r0)
        L58:
            r0 = r3
        L59:
            if (r2 == 0) goto L5e
            r2.close()
        L5e:
            if (r5 == r0) goto L61
            r3 = 1
        L61:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "need sync record: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.w8.e1():boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:55|(2:90|56)|(3:94|58|(1:60)(10:(3:61|(1:63)|64)|66|67|(1:81)|82|83|95|84|88|89))|70|(1:72)|73|83|95|84|88|89) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0067, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0068, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00a5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00a6, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyMessageRecordStorage", "dz[deleteUnreachableRecord] exception %s", r0.toString());
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g1() {
        /*
            r12 = this;
            boolean r0 = com.tencent.mm.storage.w8.f183873g
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MicroMsg.NotifyMessageRecordStorage"
            if (r0 == 0) goto Lf
            java.lang.String r0 = "sync is running"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            return r1
        Lf:
            java.lang.String r0 = "syncRecord"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            r0 = 1
            com.tencent.mm.storage.w8.f183873g = r0
            ht4.i0 r6 = r12.f183874d
            java.lang.String r7 = "notifymessage"
            java.lang.String r8 = "sync msg not in record start"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            com.tencent.mm.sdk.platformtools.x8.n(r7)     // Catch: java.lang.Exception -> L79
            java.lang.String r8 = "SELECT * FROM message AS MESSAGE LEFT JOIN (SELECT msgId AS NOTIFY_RECORD_msgId FROM NotifyMessageRecord) AS NOTIFY_RECORD ON MESSAGE.msgId = NOTIFY_RECORD.NOTIFY_RECORD_msgId WHERE MESSAGE.talker = 'notifymessage' AND NOTIFY_RECORD.NOTIFY_RECORD_msgId IS NULL"
            android.database.Cursor r8 = r6.j(r8, r2)     // Catch: java.lang.Exception -> L79
            if (r8 == 0) goto L6a
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Exception -> L77
            if (r9 != 0) goto L3a
            goto L6a
        L3a:
            com.tencent.mm.storage.i8 r9 = new com.tencent.mm.storage.i8     // Catch: java.lang.Exception -> L77
            r9.<init>()     // Catch: java.lang.Exception -> L77
            r9.convertFrom(r8)     // Catch: java.lang.Exception -> L77
            gl.f8 r9 = r12.m1(r9)     // Catch: java.lang.Exception -> L77
            un0.g r9 = (un0.g) r9     // Catch: java.lang.Exception -> L77
            if (r9 == 0) goto L4d
            r12.insertNotify(r9, r1)     // Catch: java.lang.Exception -> L77
        L4d:
            boolean r9 = r8.moveToNext()     // Catch: java.lang.Exception -> L77
            if (r9 != 0) goto L3a
            java.lang.String r9 = "sync row: %d"
            java.lang.Object[] r10 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L67
            int r11 = r8.getCount()     // Catch: java.lang.Exception -> L67
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> L67
            r10[r1] = r11     // Catch: java.lang.Exception -> L67
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r10)     // Catch: java.lang.Exception -> L67
            r10 = r0
            goto L8a
        L67:
            r9 = move-exception
            r10 = r0
            goto L7d
        L6a:
            java.lang.String r9 = "sync with no record"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)     // Catch: java.lang.Exception -> L77
            if (r8 == 0) goto L75
            r8.close()     // Catch: java.lang.Exception -> L77
        L75:
            r10 = r0
            goto L95
        L77:
            r9 = move-exception
            goto L7c
        L79:
            r8 = move-exception
            r9 = r8
            r8 = r2
        L7c:
            r10 = r1
        L7d:
            java.lang.String r9 = r9.toString()
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r11 = "dz[syncMsgNotInRecord] exception %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r11, r9)
        L8a:
            if (r8 == 0) goto L8f
            r8.close()
        L8f:
            java.lang.String r8 = "sync msg not in record finish"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
        L95:
            java.lang.String r8 = "delete unreachable record start"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            com.tencent.mm.sdk.platformtools.x8.n(r7)     // Catch: java.lang.Exception -> La5
            java.lang.String r7 = "NotifyMessageRecord"
            java.lang.String r8 = "DELETE FROM NotifyMessageRecord WHERE msgId IN (SELECT NotifyMessageRecord.msgId FROM NotifyMessageRecord LEFT JOIN message ON NotifyMessageRecord.msgId = message.msgId WHERE message.talker IS NULL OR message.talker != 'notifymessage')"
            r6.i(r7, r8)     // Catch: java.lang.Exception -> La5
            goto Lb4
        La5:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r6 = "dz[deleteUnreachableRecord] exception %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r6, r0)
            r0 = r1
        Lb4:
            java.lang.String r6 = "delete unreachable record finish"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)
            r0 = r0 & r10
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r4
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r4 = "handle msg info done, cost: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            com.tencent.mm.storage.w8.f183873g = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.w8.g1():boolean");
    }

    public gl.f8 m1(i8 i8Var) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyMessageRecordStorage", "translate origin msgInfo to target record, origin msgInfo is null", null);
            return null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.V0())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyMessageRecordStorage", "talker is null", null);
            return null;
        }
        String strS0 = S0(i8Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strS0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyMessageRecordStorage", "username is null or nil", null);
        }
        un0.g gVar = new un0.g();
        gVar.field_msgId = i8Var.getMsgId();
        gVar.field_createTime = i8Var.getCreateTime();
        gVar.field_talker = strS0;
        if (this.f183875e) {
            w55.i.c(gVar, i8Var);
        }
        gVar.field_digest = G0(i8Var);
        return gVar;
    }

    public boolean r1(i8 i8Var, String str) {
        un0.g gVar = new un0.g();
        gVar.field_msgId = i8Var.getMsgId();
        gVar.field_talker = i8Var.V0();
        if (this.f183875e) {
            w55.i.c(gVar, i8Var);
        }
        gVar.field_createTime = i8Var.getCreateTime();
        gVar.field_digest = str;
        return super.update(gVar, new String[0]);
    }

    public boolean x0(i8 i8Var) {
        un0.g gVar = new un0.g();
        gVar.field_msgId = i8Var.getMsgId();
        return super.delete(gVar, new String[0]);
    }
}
