package m31;

import android.opengl.EGL14;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f302127d;

    /* renamed from: e */
    public final /* synthetic */ f0 f302128e;

    public b0(f0 f0Var, o oVar) {
        this.f302128e = f0Var;
        this.f302127d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f302127d;
        f0 f0Var = this.f302128e;
        m2.j("MicroMsg.GameRecordableSurfaceView.RecordableImp", "hy: onSurfaceTextureDestroyed in thread! can preview: %b", Boolean.valueOf(f0Var.f302150n.get()));
        try {
            if (f0Var.f302150n.get()) {
                f0Var.f302150n.getAndSet(false);
                pm0.c cVar = f0Var.f302148i;
                if (cVar != null) {
                    cVar.n(true);
                } else {
                    m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "hy: no renderer!", null);
                }
                um0.h hVar = f0Var.f302147h;
                if (hVar != null) {
                    EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
                    um0.h hVar2 = f0Var.f302147h;
                    EGL14.eglDestroySurface(hVar2.f374256a, hVar2.f374257b);
                    p pVar = f0Var.f302143d;
                    pVar.i(pVar.f302172h);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
