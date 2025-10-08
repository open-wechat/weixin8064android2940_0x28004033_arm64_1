package ao3;

import com.tencent.mm.plugin.scanner.model.e0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.j1;
import xn3.a0;
import xn3.z;

/* loaded from: classes13.dex */
public final class f implements l {

    /* renamed from: d */
    public final xn3.p f8275d;

    /* renamed from: e */
    public final a f8276e;

    /* renamed from: f */
    public j f8277f;

    /* renamed from: g */
    public p f8278g;

    /* renamed from: h */
    public final e f8279h;

    /* renamed from: i */
    public final b f8280i;

    public f(xn3.p request, a getProductCallback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(getProductCallback, "getProductCallback");
        this.f8275d = request;
        this.f8276e = getProductCallback;
        this.f8279h = new e(this);
        this.f8280i = new b(this);
    }

    public static final void a(f fVar, a0 a0Var) {
        xn3.p pVar = fVar.f8275d;
        long j16 = pVar.f425484b;
        xn3.n nVar = new xn3.n(pVar.f425571f, a0Var);
        nVar.f425484b = pVar.f425484b;
        nVar.f425485c = pVar.f425485c;
        nVar.f425486d = pVar.f425486d;
        j jVar = new j(j16, nVar, fVar.f8280i);
        g gVar = jVar.f8290g;
        gVar.h(jVar);
        jVar.f8309d = false;
        j1.d().a(5057, jVar);
        xn3.n nVar2 = jVar.f8289f;
        int i16 = nVar2.f425485c;
        Long lValueOf = Long.valueOf(jVar.f8288e);
        Integer numValueOf = Integer.valueOf(i16);
        a0 a0Var2 = nVar2.f425567g;
        m2.j("MicroMsg.AiScanImageRetrievalTask", "doRetrieval session: %d, source: %d, reqKey size: %s", lValueOf, numValueOf, Integer.valueOf(a0Var2.f425491d.size()));
        if (i16 == 3 || i16 == 4) {
            ArrayList arrayList = new ArrayList();
            Iterator it = a0Var2.f425491d.iterator();
            while (it.hasNext()) {
                z zVar = (z) it.next();
                zVar.f425605g = 2;
                jVar.f8293m.add(Integer.valueOf(zVar.f425606h));
                arrayList.add(zVar.f425607i);
            }
            e0 e0Var = new e0(arrayList, false, null, 4, null);
            nVar2.f425487e = e0Var;
            j1.d().g(e0Var);
            gVar.e(nVar2);
        } else {
            jVar.a(i16, -1, "invalid source: " + i16);
        }
        fVar.f8277f = jVar;
    }

    public void b() {
        p pVar = this.f8278g;
        if (pVar != null) {
            boolean z16 = pVar.f8309d;
            pVar.f8308h = true;
            if (!z16) {
                pVar.f8307g.j(pVar);
            }
            j1.d().s(5105, pVar);
            j1.d().d(pVar.f8306f.f425487e);
        }
        j jVar = this.f8277f;
        if (jVar != null) {
            boolean z17 = jVar.f8309d;
            jVar.f8292i = true;
            if (!z17) {
                jVar.f8290g.j(jVar);
            }
            j1.d().s(5057, jVar);
            j1.d().d(jVar.f8289f.f425487e);
        }
        if (this.f8278g == null && this.f8277f == null) {
            this.f8276e.j(this);
        }
    }
}
