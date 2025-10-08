package cj2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.extension.reddot.x1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.r2;
import g32.t2;
import pp2.z8;
import wq4.mo3;
import wq4.nk2;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class j0 implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f24118b;

    public j0(boolean z16, i1 i1Var) {
        this.f24117a = z16;
        this.f24118b = i1Var;
    }

    @Override // g32.t2
    public boolean a(int i16, int i17, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        return false;
    }

    @Override // g32.t2
    public void b(r2 request) {
        kotlin.jvm.internal.o.g(request, "request");
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("FinderEntrance");
        if (raVarI0 != null) {
            nk2 nk2Var = raVarI0.N;
            long j16 = nk2Var.getLong(3);
            int integer = nk2Var.getInteger(9);
            if (integer == request.getInteger(11) && j16 != 0 && request.getLong(12) != 0) {
                ah0.z.a(np2.b.f313277b, "finderEnterPreloadWrongRedDotRequest", j16 == request.getLong(12), null, null, false, false, new x1(j16, request, integer, raVarI0), 60, null);
            }
        }
        if (this.f24117a) {
            request.set(10, 0);
        } else {
            request.set(10, 1);
        }
        xo2 xo2Var = new xo2();
        z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        xo2Var.set(3, Boolean.valueOf(z8VarKe.I0("TLRecommendTab") != null));
        xo2Var.set(2, Boolean.valueOf(z8VarKe.I0("TLFollow") != null));
        xo2Var.set(1, Boolean.valueOf(z8VarKe.I0("finder_tl_hot_tab") != null));
        xo2Var.set(0, Boolean.valueOf(z8VarKe.I0("FinderEntrance") != null));
        xo2Var.set(6, 0);
        request.set(30, xo2Var);
        String str = this.f24118b.f24096c;
        StringBuilder sb6 = new StringBuilder("fetchEnterLoad: [onBuildRequest] scene_status = ");
        xo2 xo2Var2 = (xo2) request.getCustom(30);
        sb6.append(xo2Var2 != null ? ah0.b0.b(xo2Var2) : null);
        m2.j(str, sb6.toString(), null);
    }

    @Override // g32.t2
    public boolean c() {
        return false;
    }

    @Override // g32.t2
    public void d() {
    }
}
