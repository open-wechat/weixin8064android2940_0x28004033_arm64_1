package hx2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cx2.e;
import gx2.g;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;
import nt0.kc;
import rj.j;

/* loaded from: classes7.dex */
public class c extends l0 {

    /* renamed from: e */
    public static final Long f265590e = 86400L;

    /* renamed from: f */
    public static final Long f265591f = 3600L;

    /* renamed from: g */
    public static final String[] f265592g = {l0.getCreateSQLs(a.R, "GroupSolitatire")};

    /* renamed from: h */
    public static final String[] f265593h = {"DROP INDEX IF EXISTS usernameIndex", "CREATE INDEX IF NOT EXISTS GroupSolitatire_usernameIndex ON GroupSolitatire ( username )", "CREATE INDEX IF NOT EXISTS usernameKeyIndex ON GroupSolitatire ( username,key )", "CREATE INDEX IF NOT EXISTS usernameKeyActiveIndex ON GroupSolitatire ( username,key,active )"};

    /* renamed from: d */
    public final i0 f265594d;

    public c(i0 i0Var) {
        super(i0Var, a.R, "GroupSolitatire", f265593h);
        this.f265594d = i0Var;
    }

    public List G0(String str, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            return arrayList;
        }
        Cursor cursorL = this.f265594d.l("GroupSolitatire", a.R.f264827c, "username=? and active=? and lastActiveTime<?", new String[]{str, i16 + "", j16 + ""}, null, null, null);
        if (cursorL == null) {
            return arrayList;
        }
        while (cursorL.moveToNext()) {
            a aVar = new a();
            aVar.convertFrom(cursorL);
            arrayList.add(aVar);
        }
        cursorL.close();
        return arrayList;
    }

    public a O0(String str, String str2) {
        Cursor cursorL;
        if (x8.K0(str) || x8.K0(str2) || (cursorL = this.f265594d.l("GroupSolitatire", a.R.f264827c, "username=? and key=?", new String[]{str, str2}, null, null, "lastActiveTime DESC")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorL.moveToNext()) {
            a aVar = new a();
            aVar.convertFrom(cursorL);
            g.n(aVar);
            arrayList.add(aVar);
        }
        cursorL.close();
        if (arrayList.size() == 0) {
            return null;
        }
        a aVar2 = (a) arrayList.get(0);
        gx2.a aVarC = ((e) n0.c(e.class)).aa().c(str);
        if (aVarC != null) {
            int i16 = aVar2.field_active;
            if (i16 == 0 && aVar2.field_lastActiveTime >= aVarC.f256778d) {
                return aVar2;
            }
            if (i16 == 1 && aVar2.field_lastActiveTime >= aVarC.f256776b) {
                return aVar2;
            }
        }
        return null;
    }

    public a R0(String str, String str2, boolean z16) {
        a aVarO0 = O0(str, str2);
        if (!z16) {
            return aVarO0;
        }
        gx2.a aVarC = ((e) n0.c(e.class)).aa().c(str);
        if (aVarO0 != null && aVarC != null) {
            int i16 = aVarO0.field_active;
            if (i16 == 1) {
                if (aVarO0.field_lastActiveTime < aVarC.f256776b) {
                    if (aVarC.f256775a) {
                        ((e) n0.c(e.class)).da().e(aVarO0, 2);
                    } else {
                        ((e) n0.c(e.class)).da().e(aVarO0, 1);
                    }
                    if (delete(aVarO0.systemRowid)) {
                        return null;
                    }
                }
            } else if (i16 == 0 && aVarO0.field_lastActiveTime < aVarC.f256778d) {
                if (aVarC.f256777c) {
                    ((e) n0.c(e.class)).da().e(aVarO0, 2);
                } else {
                    ((e) n0.c(e.class)).da().e(aVarO0, 1);
                }
                if (delete(aVarO0.systemRowid)) {
                    return null;
                }
            }
        }
        return aVarO0;
    }

    public List S0(String str, int i16) {
        Cursor cursorL;
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            return arrayList;
        }
        long jE = kc.e();
        if (i16 == 1) {
            i0 i0Var = this.f265594d;
            String[] strArr = a.R.f264827c;
            StringBuilder sb6 = new StringBuilder();
            j jVar = g.f256781a;
            sb6.append(jE - (5 * f265590e.longValue()));
            sb6.append("");
            cursorL = i0Var.l("GroupSolitatire", strArr, "username=? and active=? and lastActiveTime>=?", new String[]{str, "1", sb6.toString()}, null, null, "lastActiveTime DESC ");
        } else if (i16 == 0) {
            cursorL = this.f265594d.l("GroupSolitatire", a.R.f264827c, "username=? and active=? and lastActiveTime>=?", new String[]{str, "0", (jE - (g.p() * f265591f.longValue())) + ""}, null, null, "lastActiveTime DESC ");
        } else {
            cursorL = null;
        }
        if (cursorL == null) {
            return arrayList;
        }
        while (cursorL.moveToNext()) {
            a aVar = new a();
            aVar.convertFrom(cursorL);
            g.n(aVar);
            arrayList.add(aVar);
        }
        cursorL.close();
        return arrayList;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: d1 */
    public boolean insert(a aVar) {
        if (aVar == null) {
            return false;
        }
        j jVar = g.f256781a;
        if (aVar.L == 1 && g.F(aVar.H)) {
            return false;
        }
        aVar.field_content = g.b(aVar);
        if (aVar.N.size() > 1) {
            aVar.field_active = 1;
        } else if (aVar.field_active == -1) {
            aVar.field_active = 0;
        }
        return super.insert(aVar);
    }

    public boolean e1(a aVar, boolean z16) {
        if (aVar == null) {
            return false;
        }
        j jVar = g.f256781a;
        if (aVar.L == 1 && g.F(aVar.H)) {
            return false;
        }
        if (!z16) {
            aVar.field_content = g.b(aVar);
            if (aVar.N.size() > 1) {
                aVar.field_active = 1;
            } else if (aVar.field_active == -1) {
                aVar.field_active = 0;
            }
        }
        boolean zUpdate = update(aVar.systemRowid, aVar);
        if (zUpdate) {
            ((e) n0.c(e.class)).aa().b(aVar.field_username, aVar.field_key);
        }
        return zUpdate;
    }

    public boolean x0(String str, int i16, long j16) {
        int iDelete;
        try {
            iDelete = this.f265594d.delete("GroupSolitatire", "username=? and lastActiveTime<? and active=?", new String[]{str, j16 + "", i16 + ""});
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireStorage", "deleteExpireData username:%s lastTime:%s Exception:%s", str, Long.valueOf(j16), e16.getMessage());
            iDelete = 0;
        }
        return iDelete > 0;
    }
}
