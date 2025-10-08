package fq0;

import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import js0.a4;
import js0.m7;
import rq0.p5;

/* loaded from: classes6.dex */
public final class i1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f232742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f232743e;

    public i1(s1 s1Var, d1 d1Var) {
        this.f232742d = s1Var;
        this.f232743e = d1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.a0 a0Var;
        dq0.e eVarB = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVarB);
        s1 s1Var = this.f232742d;
        if (s1Var.K) {
            List<dq0.d> list = eVarB.f215432a;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (dq0.d dVar : list) {
                arrayList.add(dq0.d.a(dVar, null, kotlin.jvm.internal.o.b(dVar.f215428a.f29679g.get("support_multi_subtitles"), "1") ? dVar.f215429b : lo0.i.f298889h, false, null, 13, null));
            }
            eVarB = dq0.e.b(eVarB, arrayList, null, null, 6, null);
        }
        this.f232743e.setTextStyleState$plugin_mj_template_release(eVarB);
        dq0.m mVar = eVarB.f215434c;
        if (mVar instanceof dq0.h) {
            kotlinx.coroutines.l.d(s1Var.getMainScope(), null, null, new h1(s1Var, null), 3, null);
            return;
        }
        if (mVar instanceof dq0.i) {
            r3 r3Var = s1Var.L;
            if (r3Var.isShowing()) {
                r3Var.dismiss();
                return;
            }
            return;
        }
        if (mVar instanceof dq0.j) {
            return;
        }
        if (!(mVar instanceof dq0.k ? true : mVar instanceof dq0.l) || (a0Var = s1Var.L3().f348262w) == null) {
            return;
        }
        dq0.d dVar2 = (dq0.d) ph5.n0.Y(eVarB.f215432a, eVarB.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar2 != null ? dVar2.f215429b : null)) {
            String str = dVar2.f215428a.f29674b;
            p5 p5VarE3 = s1Var.E3();
            kotlin.jvm.internal.o.d(str);
            p5VarE3.getClass();
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new a4(m7Var, str, null), 3, null);
            Iterator it = ((ArrayList) a0Var.f329777g.f329860h).iterator();
            while (it.hasNext()) {
                ((pq0.b) it.next()).H(str);
            }
            dq0.b bVar = s1Var.B;
            s1Var.B = bVar != null ? dq0.b.a(bVar, null, str, null, null, null, 29, null) : null;
            dq0.b bVar2 = s1Var.E;
            s1Var.E = bVar2 != null ? dq0.b.a(bVar2, null, str, null, null, null, 29, null) : null;
            kotlinx.coroutines.l.d(s1Var.getMainScope(), null, null, new o1(s1Var, null), 3, null);
        }
    }
}
