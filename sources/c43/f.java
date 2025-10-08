package c43;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f extends SurfaceTexture {

    /* renamed from: a */
    public final /* synthetic */ g f19522a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f19522a = gVar;
    }

    @Override // android.graphics.SurfaceTexture
    public void attachToGLContext(int i16) {
        g gVar = this.f19522a;
        int i17 = gVar.f19532p;
        gVar.f19524e.post(new e(gVar));
        super.attachToGLContext(i16);
    }

    @Override // android.graphics.SurfaceTexture
    public void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        g gVar = this.f19522a;
        if (onFrameAvailableListener == null) {
            gVar.f19536t = null;
            super.setOnFrameAvailableListener(null, null);
        } else {
            if (!o.b(onFrameAvailableListener, gVar)) {
                gVar.f19536t = onFrameAvailableListener;
            }
            super.setOnFrameAvailableListener(gVar, gVar.f19524e);
        }
    }
}
