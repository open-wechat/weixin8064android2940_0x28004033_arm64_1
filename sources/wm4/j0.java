package wm4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class j0 implements p0 {

    /* renamed from: a */
    public boolean f393794a;

    /* renamed from: b */
    public lc0.y f393795b;

    /* renamed from: c */
    public long f393796c;

    /* renamed from: d */
    public final List f393797d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f393798e = new ArrayList();

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureIdentificationEffect", sb6.toString(), null);
        if (this.f393794a && yVar != null && ((k4) yVar).f393821f != this.f393796c) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureIdentificationEffect", "Cannot attach twice!", null);
            return;
        }
        lc0.y yVar2 = this.f393795b;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393795b = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        if (yVar == null) {
            c(ph5.p0.f327427d);
            this.f393796c = 0L;
            this.f393794a = false;
        } else {
            long j16 = ((k4) yVar).f393821f;
            this.f393796c = j16;
            if (j16 == 0) {
                return;
            }
            this.f393794a = true;
        }
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public final void c(List list) {
        List list2 = this.f393797d;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        if (!this.f393794a) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureIdentificationEffect", "This effect is not attached!", null);
        }
        if (this.f393794a) {
            ArrayList<oh5.o> arrayList = this.f393798e;
            for (oh5.o oVar : arrayList) {
                lc0.y yVar = this.f393795b;
                if (yVar != null) {
                    ((k4) yVar).u(((Number) oVar.f319915d).longValue());
                }
            }
            arrayList.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                lc0.y yVar2 = this.f393795b;
                Long lValueOf = yVar2 != null ? Long.valueOf(((k4) yVar2).d((String) lVar.f319908e)) : null;
                if (lValueOf != null && lValueOf.longValue() != -1) {
                    arrayList.add(new oh5.o(lValueOf, lVar.f319907d, lVar.f319908e));
                }
            }
        }
    }
}
