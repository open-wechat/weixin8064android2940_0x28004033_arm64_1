package on3;

import com.tencent.mm.plugin.scanner.model.b0;
import com.tencent.mm.plugin.scanner.model.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rd5.t0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f321127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xm3.q f321128e;

    public h(j jVar, xm3.q qVar) {
        this.f321127d = jVar;
        this.f321128e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm3.o oVar;
        j jVar = this.f321127d;
        xm3.q qVar = this.f321128e;
        if (jVar == null || (oVar = jVar.f321130a) == null) {
            return;
        }
        long j16 = oVar.f425340a;
        boolean z16 = oVar.f425341b != 2;
        if (!w6.k(oVar.f425344e)) {
            int i16 = oVar.f425341b;
            m2.e("MicroMsg.BaseAiImageUploader", "onScanFailed session: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), 999, "image not exist");
            xm3.p pVar = new xm3.p();
            pVar.f425356a = i16;
            pVar.f425357b = j16;
            pVar.f425358c = false;
            pVar.f425359d = 3;
            pVar.f425360e = 999;
            pVar.f425361f = "image not exist";
            ((t0) t0.f344539d).B(new t(qVar, j16, pVar));
            return;
        }
        if (oVar.f425350k == null && oVar.f425351l) {
            t1 t1Var = t1.f149705a;
            String imagePath = oVar.f425344e;
            kotlin.jvm.internal.o.f(imagePath, "imagePath");
            oVar.f425350k = t1Var.a(imagePath);
        }
        if (z16) {
            ho3.l.b(oVar.f425344e, 0, nn3.i.a(oVar.f425341b), new g(jVar, j16, oVar, qVar));
            return;
        }
        b0 b0Var = new b0(j16, 0, oVar.f425350k, 2, null);
        jVar.f321131b = b0Var.hashCode();
        j1.d().g(b0Var);
    }
}
