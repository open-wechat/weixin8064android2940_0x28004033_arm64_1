package dd2;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.q3;
import gl.m4;
import ht4.l0;
import ht4.y0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import r53.i3;
import rg0.j1;
import xu4.a0;

/* loaded from: classes7.dex */
public final class v extends l0 {

    /* renamed from: e */
    public static final n f210266e = new n(null);

    /* renamed from: f */
    public static final String[] f210267f;

    /* renamed from: g */
    public static final Vector f210268g;

    /* renamed from: h */
    public static a0 f210269h;

    /* renamed from: i */
    public static v f210270i;

    /* renamed from: d */
    public final a0 f210271d;

    static {
        String createSQLs = l0.getCreateSQLs(m4.D, "FinderLiveTipsBar");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f210267f = new String[]{createSQLs};
        f210268g = new Vector();
    }

    public v(a0 a0Var, kotlin.jvm.internal.i iVar) {
        super(a0Var, m4.D, "FinderLiveTipsBar", null);
        this.f210271d = a0Var;
    }

    public static final List x0(v vVar) {
        vVar.getClass();
        LinkedList linkedList = new LinkedList();
        m2.j("Finder.FinderLiveTipsBarStorage", "getAllData:SELECT * FROM FinderLiveTipsBar", null);
        Cursor cursorA = vVar.f210271d.a("SELECT * FROM FinderLiveTipsBar", null, 0);
        if (cursorA == null) {
            m2.e("Finder.FinderLiveTipsBarStorage", "getAllData failed", null);
        } else {
            while (cursorA.moveToNext()) {
                m4 m4Var = new m4();
                m4Var.convertFrom(cursorA);
                linkedList.add(m4Var);
            }
            cursorA.close();
        }
        return linkedList;
    }

    public final void G0(long j16, boolean z16) {
        String str;
        String str2 = "SELECT * FROM FinderLiveTipsBar WHERE liveId = '" + j16 + '\'';
        m2.j("Finder.FinderLiveTipsBarStorage", "deleteByLiveId, liveId:" + ah0.v.t(j16) + ", sql:" + str2, null);
        Cursor cursorA = this.f210271d.a(str2, null, 0);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                m4 m4Var = new m4();
                m4Var.convertFrom(cursorA);
                str = m4Var.field_hostRoomId;
            } else {
                str = null;
            }
            cursorA.close();
        } else {
            str = null;
        }
        int iDelete = this.f210271d.delete("FinderLiveTipsBar", "liveId= ? ", new String[]{"" + j16});
        if (iDelete < 0) {
            m2.e("Finder.FinderLiveTipsBarStorage", "deleteByLiveId failed, result:" + iDelete, null);
        } else {
            Vector vector = f210268g;
            synchronized (vector) {
                ah0.v.b0(vector, new p(j16));
            }
            m2.j("Finder.FinderLiveTipsBarStorage", "deleteByLiveId success, liveId::" + ah0.v.t(j16) + ", hostRoomId:" + str, null);
        }
        if (str != null) {
            if (z16) {
                for (zq.q qVar : ((zq.c) zq.g.f(wb5.f.class)).all()) {
                    if (zq.g.d(zq.g.f446839c, qVar)) {
                        ((v35.w) ((wb5.f) ((zq.n) qVar.get()))).b(str);
                    }
                }
            }
            R0(str);
        }
    }

    public int O0(String hostRoomId) {
        int i16;
        kotlin.jvm.internal.o.g(hostRoomId, "hostRoomId");
        Vector vector = f210268g;
        synchronized (vector) {
            Iterator it = vector.iterator();
            int i17 = 0;
            while (true) {
                i16 = -1;
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((m4) it.next()).field_hostRoomId, hostRoomId)) {
                    break;
                }
                i17++;
            }
            if (!(i17 >= 0)) {
                return 0;
            }
            m2.j("Finder.FinderLiveTipsBarStorage", "getLiveIconState " + hostRoomId, null);
            Iterator it5 = f210268g.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                m4 m4Var = (m4) it5.next();
                if (kotlin.jvm.internal.o.b(m4Var.field_hostRoomId, hostRoomId) && !m4Var.field_markRead) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
            return i16 >= 0 ? 2 : 1;
        }
    }

    public final void R0(String chatRoomId) {
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        if (!(q3VarGa instanceof y0)) {
            q3VarGa = null;
        }
        if (q3VarGa != null) {
            ah0.v.V(new u(chatRoomId, q3VarGa));
        }
    }
}
