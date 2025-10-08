package ei0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f221459e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f221460f;

    public o(v0 v0Var, SurfaceTexture surfaceTexture, int i16) {
        this.f221458d = v0Var;
        this.f221459e = surfaceTexture;
        this.f221460f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        in0.d dVar;
        pm0.c cVar;
        vh0.f fVar;
        v0 v0Var = this.f221458d;
        int iQ = v0.q(v0Var);
        wm0.o oVar = v0Var.f221507v;
        if (oVar != null) {
            vh0.i iVar = v0Var.C;
            oVar.q(this.f221459e, (iVar == null || (fVar = iVar.f381706d) == null) ? false : fVar.f381678c, iQ);
        }
        wm0.o oVar2 = v0Var.f221507v;
        if (!(oVar2 != null && ((wm0.b) oVar2).G())) {
            m2.j("MicroMsg.LiveCore", "start preview fail", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("start preview success, mirrorMode:");
        ri0.j0 j0Var = v0Var.f221499r;
        ri0.j1 j1Var = j0Var.f346182p;
        sb6.append(j1Var != null ? j1Var.Q : 0);
        sb6.append(" resolution:");
        sb6.append(iQ);
        m2.j("MicroMsg.LiveCore", sb6.toString(), null);
        ii0.b bVarB = gi0.b.f247236a.b();
        wm0.o oVar3 = v0Var.f221507v;
        bVarB.f270147a = oVar3 != null ? oVar3.f() : 0;
        wm0.o oVar4 = v0Var.f221507v;
        wm0.c cVarZ = oVar4 != null ? oVar4.z() : null;
        kotlin.jvm.internal.o.d(cVarZ);
        int i16 = this.f221460f;
        wm0.c.f393525e = i16;
        j0Var.p(cVarZ);
        wm0.o oVar5 = v0Var.f221507v;
        if ((oVar5 != null && oVar5.c() == 2) && i16 == 90 && (dVar = j0Var.f346179m) != null && (cVar = dVar.f271217c) != null) {
            cVar.r(0);
        }
        v0Var.f221511x = true;
        j0Var.setOnDrawListener(new n(v0Var));
    }
}
