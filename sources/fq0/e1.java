package fq0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f232722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f232723e;

    public e1(d1 d1Var, s1 s1Var) {
        this.f232722d = d1Var;
        this.f232723e = s1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.b bVarA;
        dq0.b bVarA2;
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232722d.setFontStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l ? true : mVar instanceof dq0.i) {
            s1 s1Var = this.f232723e;
            pq0.a0 a0Var = s1Var.L3().f348262w;
            if (a0Var == null) {
                return;
            }
            dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                String str = dVar.f215428a.f29674b;
                ArrayList arrayList = (ArrayList) a0Var.f329777g.f329860h;
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    pq0.b bVar = (pq0.b) arrayList.get(i16);
                    kotlin.jvm.internal.o.d(str);
                    bVar.getClass();
                    CaptionSegment captionSegment = bVar.f329797p;
                    captionSegment.getClass();
                    Boolean boolV0 = Boolean.FALSE;
                    Timeline timelineD = captionSegment.D();
                    if (timelineD != null) {
                        boolV0 = CaptionSegment.v0(captionSegment, str, timelineD);
                    }
                    boolV0.booleanValue();
                    bVar.G(str);
                }
                dq0.b bVar2 = s1Var.B;
                if (bVar2 != null) {
                    kotlin.jvm.internal.o.d(str);
                    bVarA = dq0.b.a(bVar2, null, null, null, str, null, 23, null);
                } else {
                    bVarA = null;
                }
                s1Var.B = bVarA;
                dq0.b bVar3 = s1Var.E;
                if (bVar3 != null) {
                    kotlin.jvm.internal.o.d(str);
                    bVarA2 = dq0.b.a(bVar3, null, null, null, str, null, 23, null);
                } else {
                    bVarA2 = null;
                }
                s1Var.E = bVarA2;
                kotlinx.coroutines.l.d(s1Var.getMainScope(), null, null, new r1(s1Var, null), 3, null);
            }
        }
    }
}
