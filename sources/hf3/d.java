package hf3;

import bv4.n0;
import hu0.j1;
import hu0.m0;
import jp1.s;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes7.dex */
public final class d implements m0 {

    /* renamed from: a */
    public final /* synthetic */ e f261257a;

    /* renamed from: b */
    public final /* synthetic */ jf3.a f261258b;

    public d(e eVar, jf3.a aVar) {
        this.f261257a = eVar;
        this.f261258b = aVar;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        o.g(event, "event");
        int iOrdinal = event.f264993a.ordinal();
        e eVar = this.f261257a;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                i.e(eVar, 1, 0, 2, null);
                ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia((String) ((n) eVar.f261262n).getValue(), 3, null, null);
                s sVar = (s) n0.c(s.class);
                long j16 = eVar.f261273f;
                jf3.a aVar = this.f261258b;
                String strF0 = aVar.F0();
                o.f(strF0, "getFromUser(...)");
                ((bf3.e) sVar).ga(1L, j16, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
                return;
            }
            if (iOrdinal == 2) {
                dm.f fVar = event.f264997e;
                if (fVar != null) {
                    eVar.f261274g = fVar.field_finishedLength;
                }
                eVar.f();
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 10 && iOrdinal != 11) {
                return;
            }
        }
        eVar.d(2, event.f264995c);
    }
}
