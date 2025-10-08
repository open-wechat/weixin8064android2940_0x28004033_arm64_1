package rm;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o7;
import ht4.i0;
import ht4.l0;
import ht4.x0;
import ht4.y0;
import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes7.dex */
public class e extends l0 implements x0 {

    /* renamed from: e, reason: collision with root package name */
    public static final Long f346921e = 604800000L;

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f346922f = {l0.getCreateSQLs(c.T, "GroupTodo")};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f346923g = {"DROP INDEX IF EXISTS todoIdIndex", "DROP INDEX IF EXISTS roomNameIndex", "CREATE INDEX IF NOT EXISTS todoIdRoomNameIndex ON GroupTodo ( todoid,roomname )", "CREATE INDEX IF NOT EXISTS roomNameCreateTimeIndex ON GroupTodo ( roomname,createtime )"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f346924d;

    public e(i0 i0Var) {
        super(i0Var, c.T, "GroupTodo", f346923g);
        this.f346924d = i0Var;
    }

    public c G0(String str, String str2) {
        Cursor cursorL;
        if (x8.K0(str) || x8.K0(str2) || (cursorL = this.f346924d.l("GroupTodo", c.T.f264827c, "roomname=? and todoid=?", new String[]{str, str2}, null, null, null)) == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorL.moveToNext()) {
                c cVar = new c();
                cVar.convertFrom(cursorL);
                arrayList.add(cVar);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return (c) arrayList.get(0);
        } finally {
            cursorL.close();
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean insert(c cVar) {
        if (cVar == null) {
            return false;
        }
        return super.insert(cVar);
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        String str = (String) obj;
        if (i16 == 5 && (y0Var instanceof o7)) {
            m2.j("MicroMsg.roomTodo.GroupTodoStorage", "delete, username %s", Integer.valueOf(i16), str);
            ((t0) t0.f344539d).g(new d(this, str));
        }
    }

    public boolean x0(c cVar) {
        if (cVar == null) {
            return true;
        }
        if (cVar.systemRowid == -1) {
            c cVarG0 = G0(cVar.field_roomname, cVar.field_todoid);
            if (cVarG0 == null) {
                return true;
            }
            cVar.systemRowid = cVarG0.systemRowid;
        }
        return delete(cVar.systemRowid);
    }
}
