package vd4;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f381035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar) {
        super(0);
        this.f381035d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f381035d;
        oVar.f();
        m2.j(oVar.f381063d, "do WindowSurfaceRenderer release", null);
        oVar.g(oVar.f381066g, 0);
        oVar.g(oVar.f381067h, 1);
        oVar.g(oVar.f381068i, 0);
        oVar.g(oVar.f381069j, 0);
        Surface surface = oVar.f381076q;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = oVar.f381075p;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        lm0.c cVar = oVar.f381072m;
        if (cVar != null) {
            cVar.close();
        }
        r1 r1Var = oVar.f381071l;
        if (r1Var != null) {
            r1Var.n();
        }
        if (oVar.f381070k != null) {
            oVar.f381067h = null;
            oVar.f381066g = null;
        }
        return oh5.f0.f319900a;
    }
}
