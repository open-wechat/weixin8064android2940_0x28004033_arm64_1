package h83;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class d extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f259893d = {l0.getCreateSQLs(c.f259892z, "MultiTalkMember"), "CREATE INDEX IF NOT EXISTS idx_MultiTalkMember  on MultiTalkMember  (  wxGroupId )"};

    public d(i0 i0Var) {
        super(i0Var, c.f259892z, "MultiTalkMember", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ac A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h83.c G0(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            java.lang.String r0 = "MicroMsg.MultiTalk.storage.MultiTalkMemberStorage"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "select memberUuid, wxGroupId, userName, inviteUserName, memberId, status,createTime  from MultiTalkMember  where wxGroupId = '"
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r14 = "' and userName ='"
            r1.append(r14)
            r1.append(r15)
            java.lang.String r14 = "'"
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            r15 = 0
            java.lang.String[] r1 = new java.lang.String[r15]
            android.database.Cursor r14 = r13.rawQuery(r14, r1)
            r1 = 0
            if (r14 == 0) goto Laa
            boolean r2 = r14.moveToNext()     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            if (r2 == 0) goto Laa
            h83.c r2 = new h83.c     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.<init>()     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            int r3 = r14.getInt(r15)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            long r3 = (long) r3     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_memberUuid = r3     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r3 = 1
            java.lang.String r4 = r14.getString(r3)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_wxGroupId = r4     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r4 = 2
            java.lang.String r5 = r14.getString(r4)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_userName = r5     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r5 = 3
            java.lang.String r6 = r14.getString(r5)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_inviteUserName = r6     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r6 = 4
            long r7 = r14.getLong(r6)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_memberId = r7     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r7 = 5
            int r8 = r14.getInt(r7)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_status = r8     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r8 = 6
            long r9 = r14.getLong(r8)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r2.field_createTime = r9     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.String r9 = "getMultiTalkMember get value for memberUuid = %s, wxGroupId = %s, userName = %s, inviteUserName = %s, memberId = %d, status = %d,createTime = %d"
            r10 = 7
            java.lang.Object[] r10 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            long r11 = r2.field_memberUuid     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r15] = r11     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.String r15 = r2.field_wxGroupId     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r3] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.String r15 = r2.field_userName     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r4] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.String r15 = r2.field_inviteUserName     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r5] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            long r3 = r2.field_memberId     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.Long r15 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r6] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            int r15 = r2.field_status     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r7] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            long r3 = r2.field_createTime     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            java.lang.Long r15 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r10[r8] = r15     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r10)     // Catch: java.lang.Exception -> L9c java.lang.Throwable -> La5
            r14.close()
            return r2
        L9c:
            r15 = move-exception
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> La5
            com.tencent.mm.sdk.platformtools.m2.e(r0, r15, r1)     // Catch: java.lang.Throwable -> La5
            goto Lac
        La5:
            r15 = move-exception
            r14.close()
            throw r15
        Laa:
            if (r14 == 0) goto Laf
        Lac:
            r14.close()
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h83.d.G0(java.lang.String, java.lang.String):h83.c");
    }

    public LinkedList O0(String str) {
        Cursor cursorRawQuery = rawQuery("select memberUuid, wxGroupId, userName, inviteUserName, memberId, status,createTime  from MultiTalkMember  where wxGroupId = '" + str + "'", new String[0]);
        LinkedList linkedList = new LinkedList();
        while (cursorRawQuery != null) {
            try {
                try {
                    if (!cursorRawQuery.moveToNext()) {
                        break;
                    }
                    c cVar = new c();
                    cVar.field_memberUuid = cursorRawQuery.getInt(0);
                    cVar.field_wxGroupId = cursorRawQuery.getString(1);
                    cVar.field_userName = cursorRawQuery.getString(2);
                    cVar.field_inviteUserName = cursorRawQuery.getString(3);
                    cVar.field_memberId = cursorRawQuery.getLong(4);
                    cVar.field_status = cursorRawQuery.getInt(5);
                    cVar.field_createTime = cursorRawQuery.getLong(6);
                    m2.j("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "getMultiTalkMemberList get value for memberUuid = %s, wxGroupId = %s, userName = %s, inviteUserName = %s, memberId = %d, status = %d,createTime = %d", Long.valueOf(cVar.field_memberUuid), cVar.field_wxGroupId, cVar.field_userName, cVar.field_inviteUserName, Long.valueOf(cVar.field_memberId), Integer.valueOf(cVar.field_status), Long.valueOf(cVar.field_createTime));
                    linkedList.add(cVar);
                } catch (Exception e16) {
                    m2.e("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", e16.toString(), null);
                }
            } finally {
                cursorRawQuery.close();
            }
        }
        if (cursorRawQuery != null) {
        }
        return linkedList;
    }

    public boolean R0(c cVar) {
        if (cVar == null) {
            m2.e("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "save. MultiTalkMember is null!", null);
            return false;
        }
        String str = cVar.field_userName;
        Cursor cursorRawQuery = rawQuery("select * from MultiTalkMember where userName = '" + str + "' and wxGroupId = '" + cVar.field_wxGroupId + "'", new String[0]);
        try {
            if (cursorRawQuery.getCount() == 0) {
                boolean zInsert = insert(cVar);
                m2.j("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "insert ret " + zInsert + " for userName = " + str, null);
                return zInsert;
            }
            boolean zUpdate = update(cVar, new String[0]);
            m2.j("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "update ret " + zUpdate + " for userName = " + str, null);
            return zUpdate;
        } catch (Exception e16) {
            m2.e("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", e16.toString(), null);
            return false;
        } finally {
            cursorRawQuery.close();
        }
    }

    public boolean e(String str) {
        m2.j("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "delete where wxGroupId = " + str, null);
        try {
            super.execSQL("MultiTalkMember", "delete from MultiTalkMember where wxGroupId = \"" + str + "\"");
            return true;
        } catch (Exception unused) {
            m2.e("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "delete fail for wxGroupId = " + str, null);
            return false;
        }
    }

    public boolean x0(String str, String str2) {
        m2.j("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "delete where wxGroupId = " + str + ",member = " + str2, null);
        try {
            super.execSQL("MultiTalkMember", "delete from MultiTalkMember where wxGroupId = \"" + str + "\" and userName = \"" + str2 + "\"");
            return true;
        } catch (Exception unused) {
            m2.e("MicroMsg.MultiTalk.storage.MultiTalkMemberStorage", "delete fail for wxGroupId = " + str + ",member = " + str2, null);
            return false;
        }
    }
}
