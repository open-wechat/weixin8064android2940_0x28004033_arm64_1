package b54;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import s44.x0;

@cv4.b
/* loaded from: classes7.dex */
public final class a0 extends bv4.w implements x0 {
    public int aa(String sessionId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16 = 0;
        if (sessionId == null || sessionId.length() == 0) {
            return 0;
        }
        c54.a aVarN = e54.x.f218689d.n();
        aVarN.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        SystemClock.uptimeMillis();
        Cursor cursorJ = aVarN.f19697d.j("select unReadCount, sum(unReadCount) from TextStatusConversation WHERE sessionId=".concat(sessionId), null);
        try {
            if (cursorJ.moveToFirst() && !cursorJ.isAfterLast()) {
                i16 = cursorJ.getInt(1);
            }
            ai5.b.a(cursorJ, null);
            m2.j("MicroMsg.TextStatus.TextStatusConversationStorage", "[getUnreadCount] sessionId=" + sessionId + ' ' + i16, null);
            return i16;
        } finally {
        }
    }
}
