package hf3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import hu0.j1;
import hu0.m0;
import jp1.s;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes7.dex */
public final class g implements m0 {

    /* renamed from: a */
    public final /* synthetic */ h f261265a;

    /* renamed from: b */
    public final /* synthetic */ jf3.a f261266b;

    public g(h hVar, jf3.a aVar) {
        this.f261265a = hVar;
        this.f261266b = aVar;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        o.g(event, "event");
        int iOrdinal = event.f264993a.ordinal();
        h hVar = this.f261265a;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                i.e(hVar, 1, 0, 2, null);
                mx.e eVar = (mx.e) n0.c(mx.e.class);
                oh5.g gVar = hVar.f261268i;
                ((at1.a) eVar).Ia((String) ((n) gVar).getValue(), 3, null, null);
                if (hVar.f261270n > 0 && !x8.K0(hVar.f261269m)) {
                    ((at1.a) ((mx.e) n0.c(mx.e.class))).Ka((String) ((n) gVar).getValue(), 3, hVar.f261269m, hVar.f261270n, null);
                }
                s sVar = (s) n0.c(s.class);
                long j16 = hVar.f261273f;
                jf3.a aVar = this.f261266b;
                String strF0 = aVar.F0();
                o.f(strF0, "getFromUser(...)");
                ((bf3.e) sVar).ga(1L, j16, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
                return;
            }
            if (iOrdinal == 2) {
                dm.f fVar = event.f264997e;
                if (fVar != null) {
                    hVar.f261274g = fVar.field_finishedLength;
                }
                hVar.f();
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 10 && iOrdinal != 11) {
                return;
            }
        }
        hVar.d(2, event.f264995c);
    }
}
