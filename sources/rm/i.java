package rm;

import android.database.Cursor;
import android.os.Looper;
import com.tencent.mm.autogen.events.NotifyGroupToolsEvent;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i extends l0 {

    /* renamed from: e */
    public static final String[] f346928e = {l0.getCreateSQLs(h.f346925v, "GroupTools")};

    /* renamed from: f */
    public static final String[] f346929f = {"DROP INDEX IF EXISTS usernameIndex", "CREATE INDEX IF NOT EXISTS GroupTools_usernameIndex ON GroupTools ( chatroomname )"};

    /* renamed from: d */
    public final i0 f346930d;

    public i(i0 i0Var) {
        super(i0Var, h.f346925v, "GroupTools", f346929f);
        this.f346930d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0 */
    public boolean insert(h hVar) {
        if (hVar == null) {
            return false;
        }
        return super.insert(hVar);
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0 */
    public boolean update(h hVar, String... strArr) {
        boolean zUpdateNotify = super.updateNotify(hVar, true, strArr);
        if (zUpdateNotify) {
            NotifyGroupToolsEvent notifyGroupToolsEvent = new NotifyGroupToolsEvent();
            notifyGroupToolsEvent.f51892g.f213997a = hVar.field_chatroomname;
            notifyGroupToolsEvent.b(Looper.getMainLooper());
        }
        return zUpdateNotify;
    }

    public h x0(String str) {
        Cursor cursorL;
        if (x8.K0(str) || (cursorL = this.f346930d.l("GroupTools", h.f346925v.f264827c, "chatroomname=?", new String[]{str}, null, null, null)) == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorL.moveToNext()) {
                h hVar = new h();
                hVar.convertFrom(cursorL);
                arrayList.add(hVar);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return (h) arrayList.get(0);
        } finally {
            cursorL.close();
        }
    }
}
