package x03;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class j0 extends bv4.w implements t50.s {

    /* renamed from: d */
    public s f419243d;

    /* renamed from: e */
    public v0 f419244e = null;

    /* renamed from: f */
    public x0 f419245f = null;

    /* renamed from: g */
    public f0 f419246g = null;

    /* renamed from: h */
    public i0 f419247h = null;

    /* renamed from: i */
    public g0 f419248i = null;

    public static j0 aa() {
        return (j0) bv4.n0.c(j0.class);
    }

    public static s da() {
        j1.b().c();
        if (aa().f419243d == null) {
            aa().f419243d = new s();
        }
        return aa().f419243d;
    }

    public static f0 fa() {
        if (aa().f419246g == null) {
            aa().f419246g = new f0();
        }
        return aa().f419246g;
    }

    public static g0 ga() {
        j1.b().c();
        if (aa().f419248i == null) {
            aa().f419248i = new g0();
        }
        return aa().f419248i;
    }

    public static i0 ma() {
        j1.b().c();
        if (aa().f419247h == null) {
            aa().f419247h = new i0();
        }
        return aa().f419247h;
    }

    public static v0 sa() {
        if (aa().f419244e == null) {
            aa().f419244e = new v0();
        }
        return aa().f419244e;
    }

    public static x0 ya() {
        if (aa().f419245f == null) {
            aa().f419245f = new x0();
        }
        return aa().f419245f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        x0 x0Var = (x0) xv0.d.a();
        synchronized (x0Var) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = x0Var.f419305b.f388252d;
            if (linkedList2 != null && !linkedList2.isEmpty()) {
                for (w03.a aVar : (w03.a[]) x0Var.f419305b.f388252d.toArray(new w03.a[0])) {
                    if (!x8.L0(aVar.f388247e)) {
                        Iterator it = aVar.f388247e.iterator();
                        boolean z16 = true;
                        while (it.hasNext()) {
                            if (((String) it.next()).equals(w1.s())) {
                                m2.j("MicroMsg.TrackRoomListMgr", "reset list info and remove self location info", null);
                                z16 = false;
                            }
                        }
                        if (z16) {
                            linkedList.add(aVar);
                        }
                    }
                }
            }
            w03.b bVar = new w03.b();
            bVar.f388252d = linkedList;
            bVar.f388253e = x0Var.f419305b.f388253e;
            x0Var.d(bVar);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        v0 v0Var = this.f419244e;
        if (v0Var != null) {
            v0Var.f419293x = null;
            v0Var.f();
            this.f419244e.a(1);
        }
        f0 f0Var = this.f419246g;
        if (f0Var != null) {
            f0Var.b();
            f0Var.f419208c.clear();
        }
        i0 i0Var = this.f419247h;
        if (i0Var != null) {
            m2.j("MicroMsg.StaticMapServer", "stop static map server", null);
            j1.d().s(a71.b.CTRL_INDEX, i0Var);
        }
        g0 g0Var = this.f419248i;
        if (g0Var != null) {
            ma().c(g0Var);
        }
    }
}
