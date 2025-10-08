package mn2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f305981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar) {
        super(0);
        this.f305981d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        lm0.c cVar = new lm0.c(false, 15L);
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
        t tVar = this.f305981d;
        tVar.f305994i = surfaceTexture;
        tVar.f305993h = new Surface(tVar.f305994i);
        SurfaceTexture surfaceTexture2 = tVar.f305994i;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(new n(tVar));
        }
        m2.j(tVar.f305988c, "createVideoTexture finished texId:" + cVar.f298746e, null);
        tVar.f305995j = cVar;
        return f0.f319900a;
    }
}
