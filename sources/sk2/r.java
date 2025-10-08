package sk2;

import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import sf2.r1;

/* loaded from: classes2.dex */
public final class r extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f356999g;

    public r(u uVar) {
        this.f356999g = uVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof g42.f) && ((g42.f) event).f236016d == 3;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        Object next;
        s0 s0VarB3;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            if (fVar.f236016d == 3) {
                u uVar = this.f356999g;
                if (uVar.f357011p) {
                    return;
                }
                float f16 = fVar.f236020h / fVar.f236021i;
                Iterator it = uVar.f357008m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((j) next).f356985n < 1.0f) {
                            break;
                        }
                    }
                }
                j jVar = (j) next;
                float f17 = jVar != null ? jVar.f356985n : 1.0f;
                if ((f17 == 1.0f) || f16 < f17 || (s0VarB3 = uVar.B3()) == null) {
                    return;
                }
                Object obj = s0VarB3.f20435i;
                r1 r1Var = obj instanceof r1 ? (r1) obj : null;
                if (r1Var != null && r1Var.getFeedObject().isPostFinish() && fVar.f236022j == r1Var.getItemId()) {
                    m2.j("FinderShareGuideManageUIC", "show popup tips with progress, curProgress=" + f16 + ", targetProgress=" + f17, null);
                    uVar.f357011p = true;
                    uVar.E3("progress");
                }
            }
        }
    }
}
