package mp0;

import androidx.lifecycle.k0;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes6.dex */
public final class e implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f306102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f306103e;

    public e(a aVar, n nVar) {
        this.f306102d = aVar;
        this.f306103e = nVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.b bVarA;
        dq0.e eVar = (dq0.e) obj;
        o.d(eVar);
        this.f306102d.setColorDataList(eVar);
        dq0.m mVar = eVar.f215434c;
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l ? true : mVar instanceof dq0.i) {
            n nVar = this.f306103e;
            nVar.getClass();
            dq0.d dVar = (dq0.d) n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                String str = dVar.f215428a.f29674b;
                pq0.o oVar = nVar.A;
                if (oVar != null) {
                    o.d(str);
                    MusicSegment musicSegment = oVar.f329834q;
                    musicSegment.getClass();
                    Boolean boolB1 = Boolean.FALSE;
                    Timeline timelineD = musicSegment.D();
                    if (timelineD != null) {
                        boolB1 = MusicSegment.B1(musicSegment, str, timelineD);
                    }
                    boolB1.booleanValue();
                }
                dq0.b bVar = nVar.f306119z;
                if (bVar != null) {
                    o.d(str);
                    bVarA = dq0.b.a(bVar, null, null, str, null, null, 27, null);
                } else {
                    bVarA = null;
                }
                nVar.f306119z = bVarA;
                kotlinx.coroutines.l.d(nVar.getMainScope(), null, null, new j(nVar, null), 3, null);
            }
        }
    }
}
