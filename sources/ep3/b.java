package ep3;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.g9;
import sn0.g0;
import wq4.cw;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e */
    public static final String[] f223011e = {l0.getCreateSQLs(a.f223010t, "SelectRecord")};

    /* renamed from: f */
    public static final String[] f223012f = {"CREATE INDEX IF NOT EXISTS SelectRecord_historyIdIndex ON SelectRecord ( historyId )"};

    /* renamed from: d */
    public final i0 f223013d;

    public b(i0 i0Var) {
        super(i0Var, a.f223010t, "SelectRecord", f223012f);
        this.f223013d = i0Var;
    }

    public i8 G0(String str) {
        Cursor cursorK;
        i8 i8Var = new i8();
        if (x8.K0(str) || (cursorK = this.f223013d.k("SelectRecord", a.f223010t.f264827c, "historyId=?", new String[]{str}, null, null, null, 2)) == null) {
            return i8Var;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorK.moveToNext()) {
                a aVar = new a();
                aVar.convertFrom(cursorK);
                arrayList.add(aVar);
            }
            if (arrayList.size() == 0) {
                return i8Var;
            }
            a aVar2 = (a) arrayList.get(0);
            return g0.ch(aVar2.field_talker, aVar2.field_msgId);
        } finally {
            cursorK.close();
        }
    }

    public a O0(String str) {
        Cursor cursorK = this.f223013d.k("SelectRecord", a.f223010t.f264827c, "historyId=?", new String[]{str}, null, null, null, 2);
        if (cursorK == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorK.moveToNext()) {
                a aVar = new a();
                aVar.convertFrom(cursorK);
                arrayList.add(aVar);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return (a) arrayList.get(0);
        } catch (Throwable th6) {
            try {
                m2.n("MicroMsg.selectRecord.SelectRecordStorage", th6, "getSelectRecordItem err", new Object[0]);
                return null;
            } finally {
                cursorK.close();
            }
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0 */
    public boolean insert(a aVar) {
        if (aVar == null) {
            return false;
        }
        return super.insert(aVar);
    }

    public boolean S0(String str, cw cwVar) {
        a aVarO0 = O0(str);
        if (aVarO0 == null) {
            m2.e("MicroMsg.selectRecord.SelectRecordStorage", "updateChatHistoryItem() called with: historyId = [" + str + "], item = [" + cwVar + "] selectRecordItem == null", null);
            return false;
        }
        aVarO0.field_chatHistoryItem = cwVar;
        boolean zUpdate = super.update(aVarO0.systemRowid, aVarO0);
        m2.j("MicroMsg.selectRecord.SelectRecordStorage", "updateChatHistoryItem() called with: historyId = [" + str + "], item = [" + cwVar + "] updateRes:%s itemsize:%s", Boolean.valueOf(zUpdate), Integer.valueOf(cwVar == null ? -1 : cwVar.f396833d.size()));
        return zUpdate;
    }

    public boolean x0(String str) {
        cw cwVar;
        LinkedList linkedList;
        a aVarO0 = O0(str);
        if (aVarO0 == null) {
            m2.e("MicroMsg.selectRecord.SelectRecordStorage", "deleteRelatedMsgs() called with: historyId = [" + str + "] selectRecordItem == null", null);
            return false;
        }
        if (TextUtils.isEmpty(aVarO0.field_talker) || (cwVar = aVarO0.field_chatHistoryItem) == null || (linkedList = cwVar.f396833d) == null || linkedList.size() <= 0) {
            return true;
        }
        try {
            Iterator it = aVarO0.field_chatHistoryItem.f396833d.iterator();
            while (it.hasNext()) {
                g9.g(aVarO0.field_talker, ((Long) it.next()).longValue());
            }
            return true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.selectRecord.SelectRecordStorage", th6, "deleteRelatedMsgs err", new Object[0]);
            return true;
        }
    }
}
