package cb5;

import android.view.View;
import android.widget.OverScroller;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class p0 implements eb5.a {

    /* renamed from: a */
    public final View f21974a;

    /* renamed from: b */
    public j f21975b;

    /* renamed from: c */
    public h f21976c;

    public p0(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f21974a = view;
    }

    public Object a(db5.d dVar, di5.l lVar, di5.a aVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        bb5.d dVar2 = dVar instanceof bb5.d ? (bb5.d) dVar : null;
        if (dVar2 == null) {
            dVar2 = bb5.d.f14100c;
        }
        j jVar = new j(this.f21974a, 0.0f, 1.0f, dVar2.f14102a, dVar2.f14103b, lVar, new l0(rVar));
        this.f21975b = jVar;
        if (!jVar.f21943j) {
            jVar.f21943j = true;
            long j16 = 0;
            jVar.f21942i = System.currentTimeMillis() + j16;
            jVar.f21934a.postDelayed(jVar.f21941h, j16);
        }
        rVar.l(new k0(jVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    public Object b(long j16, wa5.n nVar, long j17, Map map, di5.l lVar, di5.a aVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        h hVar = new h(this.f21974a, wa5.d.a(fi5.d.b(wa5.l.b(j16)), fi5.d.b(wa5.l.c(j16))), nVar != null ? wa5.o.d(nVar) : null, wa5.d.a(fi5.d.b(wa5.l.b(j17)), fi5.d.b(wa5.l.c(j17))), new n0(lVar), new o0(rVar), null);
        this.f21976c = hVar;
        if (!hVar.f21925i) {
            hVar.f21925i = true;
            OverScroller overScroller = hVar.f21923g;
            long j18 = hVar.f21918b;
            int i16 = (int) (j18 >> 32);
            int iA = wa5.c.a(j18);
            long j19 = hVar.f21920d;
            int i17 = (int) (j19 >> 32);
            int iA2 = wa5.c.a(j19);
            wa5.e eVar = hVar.f21919c;
            overScroller.fling(i16, iA, i17, iA2, eVar != null ? eVar.f390234a : 0, eVar != null ? eVar.f390236c : 0, eVar != null ? eVar.f390235b : 0, eVar != null ? eVar.f390237d : 0, 0, 0);
            hVar.f21917a.postOnAnimation(hVar.f21924h);
        }
        rVar.l(new m0(hVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }
}
