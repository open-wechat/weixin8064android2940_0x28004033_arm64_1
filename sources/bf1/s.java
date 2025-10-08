package bf1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import p003if.p0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f15036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f15037e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Surface surface) {
        super(1);
        this.f15036d = tVar;
        this.f15037e = surface;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        m2.j("MicroMsg.VideoCanvasExtTextureProducerMBImpl", "replaceCallback, newTexture: " + surfaceTexture, null);
        if (surfaceTexture == null) {
            p003if.f fVar = this.f15036d.f15038a;
            if (fVar == null) {
                kotlin.jvm.internal.o.o("videoPluginHandler");
                throw null;
            }
            fVar.Q(new p0(fVar, this.f15037e));
        } else {
            Surface surface = this.f15036d.f15043f;
            if (surface != null) {
                surface.release();
            }
            this.f15036d.f15043f = new Surface(surfaceTexture);
            t tVar = this.f15036d;
            p003if.f fVar2 = tVar.f15038a;
            if (fVar2 == null) {
                kotlin.jvm.internal.o.o("videoPluginHandler");
                throw null;
            }
            fVar2.Q(new p0(fVar2, tVar.f15043f));
        }
        return f0.f319900a;
    }
}
