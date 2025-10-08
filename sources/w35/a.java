package w35;

import bv4.n0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kx4.l;
import lq1.v;
import ph5.b1;
import ph5.c1;
import u35.n;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a */
    public static final a f388867a = new a();

    public final void a(int i16, long j16) {
        Object next;
        WeakReference weakReference = l.f294538q;
        l lVar = weakReference != null ? (l) weakReference.get() : null;
        if (lVar != null) {
            Iterator it = lVar.f294546o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                u35.a aVar = (u35.a) next;
                if ((aVar instanceof n) && ((n) aVar).f369731u.F0().f409741f == j16) {
                    break;
                }
            }
            n nVar = next instanceof n ? (n) next : null;
            if (nVar == null || i16 == -1) {
                return;
            }
            ((kq1.a) ((v) n0.c(v.class))).hc("group_msg_set_top_detach", null, c1.l(b1.d(new oh5.l("group_bar_close_scene", Integer.valueOf(i16))), nVar.b()), 26356);
        }
    }
}
