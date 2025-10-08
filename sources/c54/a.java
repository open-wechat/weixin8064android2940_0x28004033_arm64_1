package c54;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import e54.x;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import rg0.j1;
import wk5.n0;

/* loaded from: classes9.dex */
public final class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f19696e = {l0.getCreateSQLs(y44.a.f429745q1, "TextStatusConversation")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f19697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i0 db6) {
        super(db6, y44.a.f429745q1, "TextStatusConversation", g64.c.C);
        o.g(db6, "db");
        e0 e0Var = y44.a.f429745q1;
        this.f19697d = db6;
        db6.i("TextStatusConversation", "CREATE INDEX IF NOT EXISTS TextStatusConversation_type_scene_index ON TextStatusConversation(scene,type)");
    }

    public static int R0(a aVar, int i16, int i17, Object obj) {
        String str;
        if ((i17 & 1) != 0) {
            i16 = -1;
        }
        aVar.getClass();
        if (i16 < 0) {
            str = "select sum(unReadCount) from TextStatusConversation";
        } else {
            str = "select sum(unReadCount) from TextStatusConversation where updateTime > " + (i16 * 1000);
        }
        SystemClock.uptimeMillis();
        Cursor cursorJ = aVar.f19697d.j(str, null);
        try {
            int i18 = 0;
            if (cursorJ.moveToFirst() && !cursorJ.isAfterLast()) {
                i18 = cursorJ.getInt(0);
            }
            ai5.b.a(cursorJ, null);
            m2.j("MicroMsg.TextStatus.TextStatusConversationStorage", "[getUnreadCount] count=" + i18, null);
            return i18;
        } finally {
        }
    }

    public final y44.a G0(String sessionId) {
        o.g(sessionId, "sessionId");
        Cursor cursorJ = this.f19697d.j("select *, rowid from TextStatusConversation where sessionId = '" + sessionId + "' ", null);
        y44.a aVar = new y44.a();
        aVar.field_sessionId = sessionId;
        if (cursorJ != null) {
            if (cursorJ.moveToFirst()) {
                aVar.convertFrom(cursorJ);
            }
            cursorJ.close();
        }
        return aVar;
    }

    public final int O0() {
        int iR0 = R0(this, 0, 1, null);
        x xVar = x.f218689d;
        Object objM = j1.u().d().m(y2.USERINFO_TEXT_STATUS_LASTTIME_CONV_UNREAD_INT, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        return iR0 - (num != null ? num.intValue() : 0);
    }

    public final List S0(int i16, int i17, int[] iArr, int i18) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        LinkedList linkedList = new LinkedList();
        if (iArr != null) {
            String str2 = "(";
            int i19 = 0;
            for (int i26 : iArr) {
                i19++;
                if (i26 != 100) {
                    str2 = str2 + "type=" + i26;
                    if (i19 < iArr.length) {
                        str2 = str2 + " or ";
                    }
                }
            }
            str = "select *, rowid from TextStatusConversation WHERE scene=" + i18 + " and " + n0.W(str2, " or ").concat(")") + "  ORDER BY placedFlag DESC, updateTime DESC limit " + i17 + " offset " + i16;
        } else {
            str = "select *, rowid from TextStatusConversation ORDER BY placedFlag DESC, updateTime DESC limit " + i17 + " offset " + i16;
        }
        SystemClock.uptimeMillis();
        Cursor cursorJ = this.f19697d.j(str, null);
        try {
            if (cursorJ.moveToFirst()) {
                while (!cursorJ.isAfterLast()) {
                    y44.a aVar = new y44.a();
                    aVar.convertFrom(cursorJ);
                    aVar.y0();
                    linkedList.add(aVar);
                    cursorJ.moveToNext();
                }
            }
            ai5.b.a(cursorJ, null);
            m2.j("MicroMsg.TextStatus.TextStatusConversationStorage", "[query] offset=" + i16 + " pageCount=" + i17 + " type=" + iArr + " list size=" + linkedList.size() + ", scene=" + i18, null);
            return linkedList;
        } finally {
        }
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        y44.a aVar = (y44.a) f0Var;
        StringBuilder sb6 = new StringBuilder("[replace] ");
        if (aVar != null) {
            str = "sessionId=" + aVar.field_sessionId + " placedFlag=" + aVar.field_placedFlag + " unReadCount=" + aVar.field_unReadCount + " status=" + aVar.field_status + " updateTime=" + aVar.field_updateTime + " digest=" + aVar.field_digest + " digestType=" + aVar.field_digestType + " lastMsgID=" + aVar.field_lastMsgID + " unReadCount=" + aVar.field_unReadCount + "content=" + aVar.field_content + " isSend=" + aVar.field_isSend + " editingMsg=" + aVar.field_editingMsg + " systemRowId=" + aVar.systemRowid + " type=" + aVar.field_type;
        } else {
            str = null;
        }
        sb6.append(str);
        m2.j("MicroMsg.TextStatus.TextStatusConversationStorage", sb6.toString(), null);
        boolean zInsertNotify = false;
        if (aVar != null) {
            ContentValues contentValuesConvertTo = aVar.convertTo();
            String field_sessionId = aVar.field_sessionId;
            o.f(field_sessionId, "field_sessionId");
            SystemClock.uptimeMillis();
            i0 i0Var = this.f19697d;
            Cursor cursorJ = i0Var.j("select *, rowid from TextStatusConversation where sessionId = '" + field_sessionId + "' ", null);
            try {
                boolean z17 = cursorJ.getCount() > 0;
                ai5.b.a(cursorJ, null);
                if (z17) {
                    if (i0Var.e(getTableName(), contentValuesConvertTo, "sessionId = ?", new String[]{"" + aVar.field_sessionId}) > 0) {
                        zInsertNotify = true;
                    }
                } else {
                    zInsertNotify = super.insertNotify(aVar, false);
                }
                if (zInsertNotify && z16) {
                    doNotify(aVar.field_sessionId);
                }
            } finally {
            }
        }
        return zInsertNotify;
    }

    public final boolean x0(String sessionId) {
        o.g(sessionId, "sessionId");
        if (sessionId.length() == 0) {
            return false;
        }
        y44.a aVarG0 = G0(sessionId);
        int i16 = aVarG0.field_unReadCount;
        aVarG0.field_unReadCount = 0;
        aVarG0.field_readStatus = 1;
        aVarG0.field_isRedDot = 0;
        boolean zUpdate = update(aVarG0.systemRowid, aVarG0);
        doNotify(aVarG0.field_sessionId, 5, aVarG0);
        m2.j("MicroMsg.TextStatus.TextStatusConversationStorage", "[clearUnreadCount] ret=" + zUpdate + ' ' + i16 + " => " + aVarG0.field_unReadCount + " sessionId=" + sessionId, null);
        return zUpdate;
    }
}
