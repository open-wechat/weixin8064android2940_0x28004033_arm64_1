package dn0;

import android.graphics.Point;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar) {
        super(1);
        this.f215012d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (this.f215012d.f215050i) {
            int iIntValue = ((Number) this.f215012d.f215051j.f319915d).intValue();
            int iIntValue2 = ((Number) this.f215012d.f215051j.f319916e).intValue();
            int iIntValue3 = ((Number) this.f215012d.f215051j.f319917f).intValue();
            pm0.c cVar = this.f215012d.f215063v;
            if (wm0.d.f393530a.a() && cVar != null && (cVar instanceof l)) {
                l lVar = (l) cVar;
                Point point = new Point(lVar.f215073w, lVar.f215074x);
                iIntValue2 = point.x;
                iIntValue3 = point.y;
                iIntValue = 0;
            }
            kn0.b bVar = this.f215012d.f215044c;
            if (bVar != null) {
                bVar.l(iIntValue, iIntValue2, iIntValue3);
            }
            kn0.b bVar2 = this.f215012d.f215045d;
            if (bVar2 != null) {
                bVar2.l(iIntValue, iIntValue2, iIntValue3);
            }
            this.f215012d.f215050i = false;
        }
        kn0.b bVar3 = this.f215012d.f215044c;
        if (bVar3 != null) {
            bVar3.o();
        }
        kn0.b bVar4 = this.f215012d.f215045d;
        if (bVar4 != null) {
            bVar4.o();
        }
        this.f215012d.getClass();
        return f0.f319900a;
    }
}
