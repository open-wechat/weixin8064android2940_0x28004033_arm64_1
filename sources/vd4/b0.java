package vd4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f380978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f380979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, di5.l lVar) {
        super(0);
        this.f380978d = c0Var;
        this.f380979e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f380979e;
        c0 c0Var = this.f380978d;
        try {
            c0Var.f380990h = false;
            lm0.c cVar = c0Var.f380991i;
            if (cVar != null) {
                cVar.close();
            }
            SurfaceTexture surfaceTexture = c0Var.f380988f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            lm0.c cVar2 = new lm0.c(false, 14L);
            c0Var.f380991i = cVar2;
            q1 q1Var = c0Var.f380987e;
            if (q1Var != null) {
                q1Var.x(cVar2);
            }
            SurfaceTexture surfaceTexture2 = new SurfaceTexture(cVar2.f298746e);
            c0Var.f380988f = surfaceTexture2;
            surfaceTexture2.setOnFrameAvailableListener(new a0(c0Var));
            if (lVar != null) {
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.PboSurfaceRender", "switch camera failed", null);
            c0Var.f380990h = true;
            if (lVar != null) {
            }
        }
        return oh5.f0.f319900a;
    }
}
