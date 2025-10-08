package om0;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EGLContext f320688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f320689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f320690f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f320691g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(EGLContext eGLContext, k kVar, Surface surface, di5.l lVar) {
        super(0);
        this.f320688d = eGLContext;
        this.f320689e = kVar;
        this.f320690f = surface;
        this.f320691g = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture;
        try {
            if (this.f320688d == null) {
                this.f320689e.getClass();
                this.f320689e.f320730e = um0.g.l(um0.i.f374260a, this.f320690f, null, 0, 0, null, 30, null);
                this.f320689e.f320726a.k(true);
                k kVar = this.f320689e;
                pm0.c cVar = kVar.f320726a;
                synchronized (cVar) {
                    surfaceTexture = cVar.f328717i;
                }
                kVar.f320733h = surfaceTexture;
            } else {
                this.f320689e.getClass();
                this.f320689e.f320730e = um0.i.f374260a.a(this.f320688d, this.f320690f, 0, 0);
                this.f320689e.f320726a.k(false);
            }
            this.f320689e.f320747v = true;
            di5.l lVar = this.f320691g;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } catch (Exception e16) {
            m2.n(this.f320689e.f320727b, e16, "initWithSurface failed", new Object[0]);
            di5.l lVar2 = this.f320691g;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
        return oh5.f0.f319900a;
    }
}
