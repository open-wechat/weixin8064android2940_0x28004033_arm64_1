package su4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;
import wq4.dw3;
import wq4.p83;

/* loaded from: classes10.dex */
public final class e implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f359244a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f359245b;

    public e(c cVar, String str) {
        this.f359244a = cVar;
        this.f359245b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        dw3 dw3Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        m2.j("MicroMsg.GetLensInfoTask", "GetLensInfo: " + i16 + ", " + i17 + ", " + fVar.f66522c, null);
        if (i16 == 0 && i17 == 0) {
            p83 p83Var = (p83) fVar.f66523d;
            if (p83Var != null && (dw3Var = p83Var.f407184d) != null) {
                synchronized (qu4.a.f340406a) {
                    boolean z16 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    mn0.i iVar = qu4.a.f340407b;
                    oh5.l lVar = (oh5.l) iVar.get(dw3Var.f397704d);
                    if (lVar == null) {
                        lVar = new oh5.l(dw3Var, Long.valueOf(jElapsedRealtime));
                    }
                    iVar.put(dw3Var.f397704d, lVar);
                    m2.j("MicroMsg.LensInfoMemCache", "update: " + dw3Var.f397704d + ", " + jElapsedRealtime, null);
                }
            }
            c cVar = this.f359244a;
            if (cVar == null) {
                return null;
            }
            p83 p83Var2 = (p83) fVar.f66523d;
            cVar.a(0, p83Var2 != null ? p83Var2.f407184d : null);
            return f0.f319900a;
        }
        if (i16 != 4 || i17 != -436) {
            c cVar2 = this.f359244a;
            if (cVar2 == null) {
                return null;
            }
            cVar2.a(1, null);
            return f0.f319900a;
        }
        c cVar3 = this.f359244a;
        if (cVar3 != null) {
            cVar3.a(2, null);
        }
        qu4.a aVar = qu4.a.f340406a;
        String lensId = this.f359245b;
        synchronized (aVar) {
            kotlin.jvm.internal.o.g(lensId, "lensId");
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            m2.j("MicroMsg.LensInfoMemCache", "markInvalid: " + lensId + ", " + jElapsedRealtime2, null);
            qu4.a.f340408c.put(lensId, Long.valueOf(jElapsedRealtime2));
        }
        return f0.f319900a;
    }
}
