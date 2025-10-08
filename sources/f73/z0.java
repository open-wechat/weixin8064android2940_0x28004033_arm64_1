package f73;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes14.dex */
public final class z0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ a1 f226582g;

    public z0(a1 a1Var) {
        this.f226582g = a1Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        if (event instanceof h42.s) {
            int i16 = ((h42.s) event).f258965d;
            return i16 == 0 || i16 == 7 || i16 == 6;
        }
        if (!(event instanceof g42.f)) {
            return false;
        }
        int i17 = ((g42.f) event).f236016d;
        return i17 == 1 || i17 == 19 || i17 == 3 || i17 == 4 || i17 == 6 || i17 == 11 || i17 == 22 || i17 == 23;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        Object next;
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof h42.s;
        a1 a1Var = this.f226582g;
        if (!z16) {
            if (ev5 instanceof g42.f) {
                ah0.v.V(new y0(ev5, a1Var));
                return;
            }
            return;
        }
        long j16 = ((h42.s) ev5).f258972k;
        DataBuffer dataBuffer = a1Var.f226348c;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        a1Var.i("onFocus", dataBuffer, a1Var.f226352g);
        a1Var.f226346a.f226483i = j16;
        DataBuffer dataBuffer2 = a1Var.f226348c;
        if (dataBuffer2 == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        Iterator<T> it = dataBuffer2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((j5) next).getItemId() == j16) {
                    break;
                }
            }
        }
        j5 j5Var = (j5) next;
        DataBuffer dataBuffer3 = a1Var.f226348c;
        if (dataBuffer3 == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        Iterator<T> it5 = dataBuffer3.iterator();
        int i16 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((j5) it5.next()).getItemId() == j16) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (!(j5Var instanceof sf2.r1)) {
            m2.j("FinderStreamVideoLoadStrategyMonitor", "onFocus return for ".concat(a1Var.d(i16, j5Var)), null);
            return;
        }
        p0 p0VarF = a1Var.f(j16);
        if (p0VarF != null) {
            p0VarF.f226495e = true;
            o0 o0Var = p0VarF.f226492b;
            o0Var.f226471d = i16;
            o0Var.a(j42.w.h(j5Var, false, 1, null));
        }
        m2.j("FinderStreamVideoLoadStrategyMonitor", "onFocus ".concat(a1Var.d(i16, j5Var)), null);
    }
}
