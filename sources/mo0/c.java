package mo0;

import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c extends g {

    /* renamed from: a */
    public final /* synthetic */ e f306026a;

    public c(e eVar) {
        this.f306026a = eVar;
    }

    @Override // mo0.f
    public boolean a(h detector) {
        o.g(detector, "detector");
        d dVar = d.f306027d;
        e eVar = this.f306026a;
        eVar.f306035e = dVar;
        return eVar.f306034d;
    }

    @Override // mo0.f
    public void b(h detector) {
        o.g(detector, "detector");
        float fA = detector.a();
        float f16 = -(detector.f306044h - detector.f306045i);
        e eVar = this.f306026a;
        boolean z16 = eVar.f306035e == d.f306027d;
        Iterator it = eVar.f306036f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(fA, f16, z16);
        }
        eVar.f306035e = d.f306028e;
    }

    @Override // mo0.f
    public void d(h detector) {
        o.g(detector, "detector");
        d dVar = d.f306029f;
        e eVar = this.f306026a;
        eVar.f306035e = dVar;
        Iterator it = eVar.f306036f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
    }
}
