package r83;

import java.util.ArrayList;
import java.util.List;
import oh5.l;
import ph5.n0;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final List f343354a = new ArrayList();

    public final void a() {
        List list = this.f343354a;
        l lVar = (l) n0.i0(list);
        if (lVar != null) {
            ArrayList arrayList = (ArrayList) list;
        }
    }

    public final void b() {
        ((ArrayList) this.f343354a).add(new l(Long.valueOf(System.currentTimeMillis()), 0L));
    }

    public final void c() {
        l lVar = (l) n0.i0(this.f343354a);
        boolean z16 = false;
        if (lVar != null && ((Number) lVar.f319908e).longValue() == 0) {
            z16 = true;
        }
        if (z16) {
            a();
        }
    }

    public final String d() {
        return n0.e0(this.f343354a, ";", null, null, 0, null, e.f343353d, 30, null);
    }

    public final long e() {
        long jLongValue = 0;
        for (l lVar : this.f343354a) {
            long jLongValue2 = ((Number) lVar.f319908e).longValue();
            Object obj = lVar.f319907d;
            jLongValue += jLongValue2 > ((Number) obj).longValue() ? ((Number) lVar.f319908e).longValue() - ((Number) obj).longValue() : 0L;
        }
        return jLongValue / 1000;
    }
}
