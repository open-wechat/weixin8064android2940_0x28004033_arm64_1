package iw2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import cw2.m0;
import ht4.o0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public final class q extends bv4.w implements dw2.a0 {
    public void Ba(o0 storageChange) {
        kotlin.jvm.internal.o.g(storageChange, "storageChange");
        ((m0) n0.c(m0.class)).ya().remove(storageChange);
    }

    public void aa(o0 storageChange) {
        kotlin.jvm.internal.o.g(storageChange, "storageChange");
        ((m0) n0.c(m0.class)).ya().add(storageChange);
    }

    public void da(String str) {
        boolean z16;
        if (str == null) {
            z16 = false;
        } else if (d3.T3(str)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
            z16 = false;
        }
        if (z16) {
            t tVarYa = ((m0) n0.c(m0.class)).ya();
            kotlin.jvm.internal.o.d(str);
            tVarYa.x0(str);
        }
    }

    public boolean fa(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        t tVarYa = ((m0) n0.c(m0.class)).ya();
        i iVarG0 = tVarYa.G0(str);
        boolean zDeleteNotify = tVarYa.deleteNotify(iVarG0.systemRowid, false);
        tVarYa.doNotify("single", 3, iVarG0);
        return zDeleteNotify;
    }

    public t ga() {
        return ((m0) n0.c(m0.class)).ya();
    }

    public j ma() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        i iVarO0 = ((m0) n0.c(m0.class)).ya().O0();
        long j16 = iVarO0 != null ? iVarO0.field_lastMsgID : 0L;
        if (iVarO0 != null) {
            String str2 = iVarO0.field_talker;
            str = str2 == null || str2.length() == 0 ? "@gamelifehistory" : iVarO0.field_talker;
        } else {
            str = null;
        }
        j jVar = new j(str, j16, j1.u().d().v(y2.USERINFO_GAME_LIFE_LAST_SAVED_EXTERN_INFO_STRING, ""), j1.u().d().r(y2.USERINFO_GAME_LIFE_LAST_SAVED_MSG_TYPE_INT, 0), iVarO0 != null ? iVarO0.field_updateTime : 0L);
        m2.j("GameLife.ConversationService", "getLatestConversationInfo: " + jVar, null);
        return jVar;
    }

    public int sa() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorJ = ((m0) n0.c(m0.class)).ya().f274817d.j("SELECT SUM(unReadCount) FROM GameLifeConversation WHERE sessionId<>'@gamelifehistory'", null);
        try {
            int i16 = 0;
            if (cursorJ.moveToFirst() && !cursorJ.isAfterLast()) {
                i16 = cursorJ.getInt(0);
            }
            ai5.b.a(cursorJ, null);
            m2.j("GameLife.ConversationStorage", "[getTotalUnreadCount] " + i16, null);
            return i16;
        } finally {
        }
    }

    public int ya(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        boolean z17 = true;
        int i16 = 0;
        if (str == null) {
            z16 = false;
        } else if (d3.T3(str)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
            z16 = false;
        }
        if (!z16) {
            return 0;
        }
        t tVarYa = ((m0) n0.c(m0.class)).ya();
        kotlin.jvm.internal.o.d(str);
        if (!d3.T3(str)) {
            m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
            z17 = false;
        }
        if (z17) {
            Cursor cursorJ = tVarYa.f274817d.j("SELECT sessionId from GameLifeConversation WHERE sessionId='" + str + '\'', null);
            try {
                if (cursorJ.moveToFirst() && !cursorJ.isAfterLast()) {
                    i16 = cursorJ.getInt(0);
                }
                ai5.b.a(cursorJ, null);
                m2.j("GameLife.ConversationStorage", "[getUnreadCount] " + str + ' ' + i16, null);
            } finally {
            }
        }
        return i16;
    }
}
