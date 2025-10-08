package vd4;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f381120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f381121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c0 c0Var, di5.l lVar) {
        super(0);
        this.f381120d = c0Var;
        this.f381121e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar;
        int i16;
        c0 c0Var = this.f381120d;
        if ((c0Var.f380986d != null || c0Var.f380992j) && (lVar = this.f381121e) != null) {
            lVar.invoke(c0Var);
        }
        c0 c0Var2 = this.f381120d;
        c0Var2.f380992j = true;
        c0Var2.f380994l = this.f381121e;
        um0.h hVarL = um0.g.l(um0.i.f374260a, null, null, c0Var2.f380983a, c0Var2.f380984b, null, 16, null);
        c0Var2.f380986d = hVarL;
        hd4.c cVarL = yc4.v.fa().l("CAMERA");
        if (cVarL != null) {
            cVarL.f260707d = hVarL;
        }
        int i17 = c0Var2.f380983a;
        int i18 = c0Var2.f380984b;
        c0Var2.f380987e = new q1(i17, i18, i17, i18, 2, 1);
        if (c0Var2.f380999q) {
            m2.j("MicroMsg.PboSurfaceRender", "render YT face-beauty algorithm", null);
            i16 = 2;
        } else {
            i16 = 0;
        }
        c0Var2.f381000r = i16;
        c0Var2.b(new x(c0Var2));
        lm0.c cVar = new lm0.c(false, 14L);
        c0Var2.f380991i = cVar;
        int i19 = c0Var2.f380983a;
        int i26 = c0Var2.f380984b;
        cVar.f298751m = i19;
        cVar.f298752n = i26;
        q1 q1Var = c0Var2.f380987e;
        if (q1Var != null) {
            q1Var.x(cVar);
        }
        c0Var2.f380988f = new SurfaceTexture(cVar.f298746e);
        c0Var2.f380989g = new Surface(c0Var2.f380988f);
        SurfaceTexture surfaceTexture = c0Var2.f380988f;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(new s(c0Var2));
        }
        ((rd5.t0) rd5.t0.f344539d).B(new t(c0Var2));
        m2.j("MicroMsg.PboSurfaceRender", "init create PboSurfaceRender, width:" + c0Var2.f380983a + ", height:" + c0Var2.f380984b, null);
        this.f381120d.f380993k = false;
        return oh5.f0.f319900a;
    }
}
