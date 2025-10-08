package m31;

import android.graphics.Rect;
import android.opengl.EGL14;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SurfaceHolder f302190d;

    /* renamed from: e */
    public final /* synthetic */ o f302191e;

    /* renamed from: f */
    public final /* synthetic */ f0 f302192f;

    public z(f0 f0Var, SurfaceHolder surfaceHolder, o oVar) {
        this.f302192f = f0Var;
        this.f302190d = surfaceHolder;
        this.f302191e = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f302192f.f302146g = this.f302190d.getSurface();
        Surface surface = this.f302192f.f302146g;
        if (surface == null || !surface.isValid()) {
            Surface surface2 = this.f302192f.f302146g;
            if (surface2 == null) {
                m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "surface is null!", null);
            } else if (!surface2.isValid()) {
                m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "surface is disable!", null);
            }
        } else {
            m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "surface switch to record!", null);
            this.f302192f.f302152p = true;
            f0 f0Var = this.f302192f;
            f0Var.f302147h = um0.i.f374260a.k(f0Var.f302146g, null, 0, 0, EGL14.EGL_NO_CONTEXT);
            pm0.c cVar = this.f302192f.f302148i;
            if (cVar != null) {
                cVar.onSurfaceCreated(null, null);
                Rect surfaceFrame = this.f302190d.getSurfaceFrame();
                this.f302192f.f302148i.t(surfaceFrame.width(), surfaceFrame.height());
                this.f302192f.f302148i.u(surfaceFrame.width(), surfaceFrame.height());
                this.f302192f.f302148i.k(true);
            } else {
                m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "renderer is null!", null);
            }
        }
        this.f302192f.f302143d.h(this.f302190d);
        this.f302192f.f302143d.b(this.f302191e);
    }
}
