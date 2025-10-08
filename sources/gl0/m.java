package gl0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@cv4.b
/* loaded from: classes6.dex */
public final class m extends bv4.w implements sg.k {

    /* renamed from: f */
    public static final int f254137f;

    /* renamed from: d */
    public boolean f254138d;

    /* renamed from: e */
    public final oh5.g f254139e = oh5.h.b(oh5.i.f319903d, l.f254129d);

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f254137f = vs4.c.a() || v9.f182561c ? 1 : 24;
    }

    public List Ba() {
        return ph5.c0.i(z9.f182649a, z9.f182650b, z9.f182651c, z9.f182654f, z9.f182655g, z9.f182656h, z9.f182657i, z9.f182658j);
    }

    public void Ca(sg.j stats) {
        kotlin.jvm.internal.o.g(stats, "stats");
        if (this.f254138d) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            stats.f(context);
        }
        synchronized (ya()) {
            ya().add(stats);
        }
    }

    public void aa() {
        synchronized (ya()) {
            Iterator it = ya().iterator();
            while (it.hasNext()) {
                ((sg.j) it.next()).d();
            }
        }
    }

    public void da() {
        synchronized (ya()) {
            Iterator it = ya().iterator();
            while (it.hasNext()) {
                ((sg.j) it.next()).e();
            }
        }
    }

    public void fa(boolean z16) {
        synchronized (ya()) {
            Iterator it = ya().iterator();
            while (it.hasNext()) {
                ((sg.j) it.next()).b(z16);
            }
        }
    }

    public void ga(long j16) {
        synchronized (ya()) {
            Iterator it = ya().iterator();
            while (it.hasNext()) {
                ((sg.j) it.next()).c(j16);
            }
        }
        synchronized (ya()) {
            Iterator it5 = ya().iterator();
            while (it5.hasNext()) {
                ((sg.j) it5.next()).a();
            }
        }
    }

    public final void ma(f4.a aVar) {
        p1 p1VarA = p1.f254161d.a();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p1VarA.getClass();
        List listN = zg.c.n(context);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((f4.d) it.next()).f225779b);
        }
        List listQ0 = ph5.n0.Q0(arrayList);
        for (String str : Ba()) {
            if (listQ0.contains(str)) {
                aVar.accept(str);
            }
        }
    }

    public long sa() {
        return r4.G().getLong("batt_last_charged_r2", 0L);
    }

    public final LinkedList ya() {
        return (LinkedList) this.f254139e.getValue();
    }
}
