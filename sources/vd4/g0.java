package vd4;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f381018d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(n0 n0Var) {
        super(0);
        this.f381018d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        um0.h hVarL = um0.g.l(um0.i.f374260a, null, null, 1, 1, null, 16, null);
        n0 n0Var = this.f381018d;
        n0Var.f381070k = hVarL;
        hd4.c cVarL = yc4.v.fa().l("DECODE");
        if (cVarL != null) {
            cVarL.f260707d = hVarL;
        }
        n0Var.f381071l = new s0(0, 0, 0, 0, 1, 2, 8, null);
        lm0.c cVarB = lm0.b.b(false, 14L);
        n0Var.f381072m = cVarB;
        n0Var.d(new m(n0Var, cVarB));
        n0Var.f381075p = new SurfaceTexture(cVarB.f298746e);
        n0Var.f381076q = new Surface(n0Var.f381075p);
        SurfaceTexture surfaceTexture = n0Var.f381075p;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(new f0(n0Var, cVarB));
        }
        di5.l lVar = n0Var.f381057u;
        if (lVar != null) {
            lVar.invoke(n0Var);
        }
        return oh5.f0.f319900a;
    }
}
