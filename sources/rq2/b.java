package rq2;

import a10.s0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class b extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ o f348555b;

    public b(o oVar) {
        this.f348555b = oVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        o oVar = this.f348555b;
        m2.j(oVar.f348591j, "backgroundCallback onEnterBackground", null);
        if (oVar.f348589h != null) {
            synchronized (oVar.f348594m) {
                de5.c cVar = oVar.f348593l;
                if (cVar != null) {
                    cVar.cancel(false);
                    oVar.f348593l = null;
                }
            }
        }
        oVar.a(0L, g0.f348571e);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        o oVar = this.f348555b;
        m2.j(oVar.f348591j, "backgroundCallback onExitBackground", null);
        oVar.b();
        if (oVar.f348587f) {
            ((s0) ((b10.y) n0.c(b10.y.class))).Ba(false);
        } else if (oVar.f348588g) {
            ((s0) ((b10.y) n0.c(b10.y.class))).Ba(true);
        }
    }
}
