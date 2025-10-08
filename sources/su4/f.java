package su4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class f extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(c65.b bVar, String lensId, c cVar) {
        dw3 dw3Var;
        boolean z16;
        super(bVar, lensId, cVar);
        kotlin.jvm.internal.o.g(lensId, "lensId");
        m2.j("MicroMsg.GetLensInfoTask", "GetLensInfoTaskImpl: ".concat(lensId), null);
        qu4.a aVar = qu4.a.f340406a;
        synchronized (aVar) {
            mn0.i iVar = qu4.a.f340407b;
            oh5.l lVar = (oh5.l) iVar.get(lensId);
            if (lVar != null) {
                long jLongValue = ((Number) lVar.f319908e).longValue();
                boolean z17 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - jLongValue > 180000) {
                    iVar.remove(lensId);
                    m2.j("MicroMsg.LensInfoMemCache", "get: expired " + lensId + ", " + ((Number) lVar.f319908e).longValue(), null);
                } else {
                    m2.j("MicroMsg.LensInfoMemCache", "get: from cache " + lensId + ", " + ((Number) lVar.f319908e).longValue(), null);
                    dw3Var = (dw3) lVar.f319907d;
                }
            }
            dw3Var = null;
        }
        synchronized (aVar) {
            mn0.i iVar2 = qu4.a.f340408c;
            Long l16 = (Long) iVar2.get(lensId);
            if (l16 != null) {
                long jLongValue2 = l16.longValue();
                boolean z18 = x8.f182599a;
                if (SystemClock.elapsedRealtime() - jLongValue2 > 180000) {
                    iVar2.remove(lensId);
                    m2.j("MicroMsg.LensInfoMemCache", "isInvalid: expired " + lensId + ", " + jLongValue2, null);
                } else {
                    m2.j("MicroMsg.LensInfoMemCache", "isInvalid: from cache " + lensId + " invalid", null);
                    z16 = true;
                }
            }
            z16 = false;
        }
        if (z16) {
            if (cVar != null) {
                cVar.a(2, null);
            }
        } else {
            if (dw3Var != null) {
                if (cVar != null) {
                    cVar.a(0, dw3Var);
                    return;
                }
                return;
            }
            a aVar2 = new a(lensId);
            aVar2.f66560i = true;
            ma5.g gVarJ = aVar2.j();
            gVarJ.H(new e(cVar, lensId));
            if (bVar != null) {
                gVarJ.m(bVar);
            }
        }
    }
}
