package h83;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import wv0.j;

/* loaded from: classes7.dex */
public class b extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f259891d = {l0.getCreateSQLs(j.F, "MultiTalkInfo"), "CREATE INDEX IF NOT EXISTS idx_MultiTalkInfo_key  on MultiTalkInfo  (  wxGroupId )"};

    static {
        new a();
    }

    public b(i0 i0Var) {
        super(i0Var, j.F, "MultiTalkInfo", null);
    }

    public boolean e(String str) {
        m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "delete id = %s", str);
        try {
            super.execSQL("MultiTalkInfo", "delete from MultiTalkInfo where wxGroupId = \"" + str + "\"");
            return true;
        } catch (Exception unused) {
            m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "delete fail for wxGroupId = " + str, null);
            return false;
        }
    }

    public j x0(String str) {
        m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "getMultiTaklInfo for wxGroupId = %s", str);
        Cursor cursorRawQuery = rawQuery("select wxGroupId, groupId, roomId, roomKey, routeId, inviteUserName,memberCount,createTime,state,ilinkRoomId from MultiTalkInfo where wxGroupId = '" + str + "'", new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToNext()) {
                    j jVar = new j();
                    jVar.field_wxGroupId = cursorRawQuery.getString(0);
                    jVar.field_groupId = cursorRawQuery.getString(1);
                    jVar.field_roomId = cursorRawQuery.getInt(2);
                    jVar.field_roomKey = cursorRawQuery.getLong(3);
                    jVar.field_routeId = cursorRawQuery.getInt(4);
                    jVar.field_inviteUserName = cursorRawQuery.getString(5);
                    jVar.field_memberCount = cursorRawQuery.getInt(6);
                    jVar.field_createTime = cursorRawQuery.getLong(7);
                    jVar.field_state = cursorRawQuery.getInt(8);
                    jVar.field_ilinkRoomId = cursorRawQuery.getLong(9);
                    m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "getMultiTalkInfo got value for wxGroupId = %s, groupId=%s, roomId = %d, roomKey = %d, routeId = %d,inviteUser=%s,memberCount=%d, createTime=%d,field_state=%d, ilinkroomid=%d", jVar.field_wxGroupId, jVar.field_groupId, Integer.valueOf(jVar.field_roomId), Long.valueOf(jVar.field_roomKey), Integer.valueOf(jVar.field_routeId), jVar.field_inviteUserName, Integer.valueOf(jVar.field_memberCount), Long.valueOf(jVar.field_createTime), Integer.valueOf(jVar.field_state), Long.valueOf(jVar.field_ilinkRoomId));
                    return jVar;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "getMultiTalkInfo error! " + e16.toString(), null);
                return null;
            } finally {
                cursorRawQuery.close();
            }
        }
        return cursorRawQuery != null ? null : null;
    }
}
