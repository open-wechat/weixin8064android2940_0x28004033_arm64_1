package u34;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import nt0.w1;
import rg0.j1;
import wq4.f76;

@cv4.b
/* loaded from: classes9.dex */
public class l extends bv4.w implements t50.r {

    /* renamed from: d */
    public f0 f369624d;

    /* renamed from: f */
    public t f369626f;

    /* renamed from: g */
    public v f369627g;

    /* renamed from: e */
    public final p f369625e = new p();

    /* renamed from: h */
    public final com.tencent.mm.network.s0 f369628h = new k(this);

    public static l aa() {
        return (l) bv4.n0.c(l.class);
    }

    public static p da() {
        return aa().f369625e;
    }

    public static v fa() {
        if (aa().f369627g == null) {
            aa().f369627g = new v();
        }
        return aa().f369627g;
    }

    public static f0 ga() {
        if (aa().f369624d == null) {
            com.tencent.mm.network.s0 s0Var = aa().f369628h;
            j1.i();
            j1.n().a(s0Var);
            aa().f369624d = new f0();
        }
        return aa().f369624d;
    }

    public static t ma() {
        if (aa().f369626f == null) {
            aa().f369626f = new t();
        }
        return aa().f369626f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        t tVar = (t) wv0.l.a();
        synchronized (tVar) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = tVar.f369666b.f351687d;
            if (linkedList2 != null && !linkedList2.isEmpty()) {
                for (s34.a aVar : (s34.a[]) tVar.f369666b.f351687d.toArray(new s34.a[0])) {
                    if (!x8.L0(aVar.f351685e)) {
                        Iterator it = aVar.f351685e.iterator();
                        boolean z16 = true;
                        while (it.hasNext()) {
                            f76 f76Var = (f76) it.next();
                            Objects.toString(f76Var);
                            if (f76Var.f398857e.equals(w1.s())) {
                                m2.j("MicroMsg.TalkRoomInfoListMgr", "reset list info and remove self location info", null);
                                z16 = false;
                            }
                        }
                        if (z16) {
                            linkedList.add(aVar);
                        }
                    }
                }
            }
            s34.b bVar = new s34.b();
            bVar.f351687d = linkedList;
            tVar.e(bVar);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        com.tencent.mm.network.s0 s0Var = this.f369628h;
        j1.i();
        j1.n().d(s0Var);
        f0 f0Var = this.f369624d;
        if (f0Var != null) {
            f0Var.i();
            this.f369624d = null;
        }
    }
}
