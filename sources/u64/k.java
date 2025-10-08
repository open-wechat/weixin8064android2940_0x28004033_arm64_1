package u64;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v64.x f370337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v64.a f370338f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, v64.x xVar, v64.a aVar) {
        super(1);
        this.f370336d = rVar;
        this.f370337e = xVar;
        this.f370338f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        r rVar = this.f370336d;
        m2.j(rVar.f370352g, "real set videoPlayer inputSurface:" + surfaceTexture, null);
        v64.x xVar = this.f370337e;
        xVar.getClass();
        String str = xVar.f379507k;
        m2.j(str, "setInputSurface:" + surfaceTexture, null);
        y64.v vVar = xVar.f379508l;
        if (surfaceTexture != null) {
            m2.j(str, "setInputSurface, default buffer size:[" + xVar.f379511o + ", " + xVar.f379512p + ']', null);
            int i17 = xVar.f379511o;
            if (i17 > 0 && (i16 = xVar.f379512p) > 0) {
                surfaceTexture.setDefaultBufferSize(i17, i16);
            }
            vVar.J(new Surface(surfaceTexture), false);
        } else {
            vVar.J(null, false);
        }
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(new q(rVar, surfaceTexture));
        }
        this.f370338f.f379453j = true;
        return oh5.f0.f319900a;
    }
}
