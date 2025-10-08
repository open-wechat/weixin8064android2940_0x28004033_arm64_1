package wm4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class l0 implements q0 {

    /* renamed from: a */
    public boolean f393842a;

    /* renamed from: b */
    public lc0.y f393843b;

    /* renamed from: c */
    public long f393844c;

    /* renamed from: d */
    public final List f393845d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f393846e = new ArrayList();

    /* renamed from: f */
    public long f393847f;

    /* renamed from: g */
    public di5.a f393848g;

    /* renamed from: h */
    public di5.a f393849h;

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureRenderEffect", sb6.toString(), null);
        if (this.f393842a && yVar != null && ((k4) yVar).f393821f != this.f393844c) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureRenderEffect", "Cannot attach twice!", null);
            return;
        }
        lc0.y yVar2 = this.f393843b;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393843b = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        if (yVar != null) {
            long j16 = ((k4) yVar).f393821f;
            this.f393844c = j16;
            if (j16 == 0) {
                return;
            }
            this.f393842a = true;
            return;
        }
        c(ph5.p0.f327427d, null, null);
        long j17 = this.f393847f;
        if (j17 != 0) {
            lc0.y yVar3 = this.f393843b;
            if (yVar3 != null) {
                ((k4) yVar3).A(j17, null);
            }
            this.f393847f = 0L;
        }
        this.f393844c = 0L;
        this.f393842a = false;
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public final void c(List list, di5.a aVar, di5.a aVar2) {
        this.f393848g = aVar;
        this.f393849h = aVar2;
        List list2 = this.f393845d;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        if (!this.f393842a) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureRenderEffect", "This effect is not attached!", null);
        }
        if (this.f393842a) {
            ArrayList<oh5.o> arrayList = this.f393846e;
            for (oh5.o oVar : arrayList) {
                lc0.y yVar = this.f393843b;
                if (yVar != null) {
                    ((k4) yVar).u(((Number) oVar.f319915d).longValue());
                }
            }
            arrayList.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                lc0.y yVar2 = this.f393843b;
                Long lValueOf = yVar2 != null ? Long.valueOf(((k4) yVar2).d((String) lVar.f319908e)) : null;
                if (lValueOf != null && lValueOf.longValue() != -1) {
                    arrayList.add(new oh5.o(lValueOf, lVar.f319907d, lVar.f319908e));
                }
            }
        }
    }

    public boolean d(int i16) {
        Object next;
        Iterator it = this.f393846e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) ((oh5.o) next).f319915d).longValue() == ((long) i16)) {
                break;
            }
        }
        return next != null;
    }
}
