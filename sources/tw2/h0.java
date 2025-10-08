package tw2;

import android.opengl.EGLContext;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import qb2.nc;
import s00.x0;

/* loaded from: classes13.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f367490d;

    public h0(m0 m0Var) {
        this.f367490d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f367490d;
        m0Var.getClass();
        m0Var.getClass();
        w wVar = m0Var.f367506o;
        if (wVar != null) {
            System.currentTimeMillis();
            long j16 = m0Var.f367507p;
            m0Var.f367507p = System.currentTimeMillis();
            lm0.c cVarC = m0Var.f367502h.c();
            wVar.H = cVarC != null ? cVarC.f298746e : -1;
            wVar.o();
            System.currentTimeMillis();
            lm0.c cVar = wVar.f346939i;
            if (cVar != null) {
                x0 x0Var = (x0) bv4.n0.c(x0.class);
                EGLContext eglContext = m0Var.c().f374258c;
                int i16 = cVar.f298746e;
                int i17 = cVar.f298751m;
                int i18 = cVar.f298752n;
                ((v4) x0Var).getClass();
                kotlin.jvm.internal.o.g(eglContext, "eglContext");
                v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.p0(eglContext, i16, i17, i18, 0L, false);
                }
                if (System.currentTimeMillis() - m0Var.f367508q > 10000) {
                    m0Var.f367508q = System.currentTimeMillis();
                    m2.j("MicroMsg.GameLiveRenderManager", "send external data: " + cVar.f298746e + " size:" + cVar.f298751m + ' ' + cVar.f298752n + " cost:" + (System.currentTimeMillis() - m0Var.f367507p), null);
                }
            }
        }
    }
}
