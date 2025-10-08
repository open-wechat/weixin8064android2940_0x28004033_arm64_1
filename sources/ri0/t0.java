package ri0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f346228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(z0 z0Var) {
        super(0);
        this.f346228d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        um0.g gVar = um0.i.f374260a;
        z0 z0Var = this.f346228d;
        z0Var.f346300l = gVar.j(z0Var.f346290b, z0Var.f346291c, z0Var.f346289a);
        int i16 = z0Var.f346290b;
        int i17 = z0Var.f346291c;
        z0Var.f346295g = new f1(i16, i17, i16, i17, 2, 0, 32, null);
        lm0.c cVar = new lm0.c(false, 18L);
        f1 f1Var = z0Var.f346295g;
        if (f1Var != null) {
            f1Var.Q = cVar.f298746e;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
        z0Var.f346296h = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(z0Var.f346290b, z0Var.f346291c);
        SurfaceTexture surfaceTexture2 = z0Var.f346296h;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(new y0(z0Var));
        }
        z0Var.f346299k = new Surface(z0Var.f346296h);
        z0Var.f346292d.invoke(z0Var);
        StringBuilder sb6 = new StringBuilder("Renderer info:");
        f1 f1Var2 = z0Var.f346295g;
        sb6.append(f1Var2 != null ? f1Var2.C() : null);
        m2.j("LiveScreenShareRender", sb6.toString(), null);
        f1 f1Var3 = z0Var.f346295g;
        if (f1Var3 != null) {
            f1Var3.P++;
        }
        return oh5.f0.f319900a;
    }
}
