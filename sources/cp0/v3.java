package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rq0.pb;

/* loaded from: classes6.dex */
public abstract class v3 {
    public static final void a(pq0.a0 a0Var, i1 i1Var) {
        boolean zY = a0Var.y();
        j jVar = (j) i1Var.f65158w;
        if (jVar != null) {
            jVar.J(zY);
        }
    }

    public static final void b(i1 i1Var, MJTime mJTime) {
        bg.m mVar;
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 != null && a0VarK4.e(mJTime)) {
            Iterator it = ((ArrayList) a0VarK4.f329777g.f329857e).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                if ((rVar instanceof pq0.f) && (mVar = rVar.f329849c) != bg.m.Transition) {
                    if (mVar == bg.m.ImageClip) {
                        ((pq0.f) rVar).v(mJTime);
                    } else if (rVar.g().bigThan(mJTime)) {
                        ((pq0.f) rVar).v(mJTime);
                    } else {
                        pq0.f fVar = (pq0.f) rVar;
                        ElementSegment elementSegment = fVar.f329810f;
                        elementSegment.getClass();
                        MJTime mJTimeX = MJTime.ZeroTime;
                        Timeline timelineD = elementSegment.D();
                        if (timelineD != null) {
                            mJTimeX = ElementSegment.X(elementSegment, timelineD);
                        }
                        kotlin.jvm.internal.o.f(mJTimeX, "getTailExpandableDuration(...)");
                        if (rVar.g().add(mJTimeX).bigThan(mJTime)) {
                            fVar.v(mJTime);
                        } else {
                            MJTime mJTimeAdd = rVar.g().add(mJTimeX);
                            kotlin.jvm.internal.o.f(mJTimeAdd, "add(...)");
                            fVar.v(mJTimeAdd);
                            fVar.w(mJTime);
                        }
                    }
                }
            }
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = i1Var.getContext().getString(R.string.lm0);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new r3(i1Var, a0VarK4, null), 3, null);
        }
    }

    public static final void c(i1 i1Var) {
        int i16;
        MJID mjid;
        kotlin.jvm.internal.o.g(i1Var, "<this>");
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 == null) {
            return;
        }
        hp0.q qVar = new hp0.q(i1Var.getContext());
        List list = a0VarK4.f329777g.f329857e;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            bg.m mVar = ((pq0.r) next).f329849c;
            if (((mVar == bg.m.ImageClip || mVar == bg.m.MovieClip || mVar == bg.m.VideoClip) ? 1 : 0) != 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            oq0.g gVar = a0VarK4.H;
            if (!zHasNext) {
                qVar.N(arrayList2);
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new hp0.a(gVar, (gp0.n) it6.next(), null), 3, null);
                }
                pq0.r rVarN = a0VarK4.n();
                if (rVarN != null && (mjid = rVarN.f329848b) != null) {
                    qVar.M(mjid);
                }
                qVar.setResult(Boolean.TRUE);
                qVar.H();
                qVar.setOnAttached(new hp0.b(i1Var));
                qVar.setOnItemGrabbed(new hp0.c(a0VarK4, i1Var));
                qVar.setOnSegmentSwitch(new hp0.d(a0VarK4, qVar));
                qVar.setOnItemReleased(new hp0.f(i1Var, a0VarK4));
                qVar.setOnSegmentClicked(new hp0.g(a0VarK4, i1Var));
                qVar.I(new hp0.h(qVar, i1Var), new hp0.i(qVar, i1Var));
                qVar.setPanelResultListener(new hp0.j(qVar, i1Var));
                a0VarK4.A.observe(i1Var.Q3(), new hp0.k(qVar, a0VarK4));
                i1Var.b4(qVar);
                return;
            }
            Object next2 = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            MJID mjid2 = ((pq0.r) next2).f329848b;
            arrayList2.add(new gp0.n(mjid2, gVar.d(mjid2), i17, false, false, 24, null));
            i16 = i17;
        }
    }
}
