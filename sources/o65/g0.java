package o65;

import android.graphics.SurfaceTexture;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f316922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f316923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316924f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316925g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f316926h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f316927i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, int i16, int i17, int i18, String str, di5.l lVar) {
        super(0);
        this.f316922d = i0Var;
        this.f316923e = i16;
        this.f316924f = i17;
        this.f316925g = i18;
        this.f316926h = str;
        this.f316927i = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iCreateTexture = RenderContext.createTexture(36197);
        i0 i0Var = this.f316922d;
        r65.b.c(i0Var.f316931t, "newVideoInputTexture id:" + iCreateTexture, new Object[0]);
        SurfaceTexture surfaceTexture = new SurfaceTexture(iCreateTexture);
        z zVar = new z(this.f316926h, new a0(iCreateTexture, true, this.f316923e, this.f316924f, this.f316925g, surfaceTexture), null);
        surfaceTexture.setOnFrameAvailableListener(e0.f316913d);
        i0Var.f316932u.add(zVar);
        r65.d.b(new f0(this.f316927i, surfaceTexture));
        return oh5.f0.f319900a;
    }
}
