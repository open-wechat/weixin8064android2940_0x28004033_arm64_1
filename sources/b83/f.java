package b83;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f13051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f13052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, c cVar, j jVar) {
        super(1);
        this.f13050d = str;
        this.f13051e = cVar;
        this.f13052f = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MTR.RenderTargetHolder", "onSurfaceTextureDestroyed " + this.f13050d + ' ' + it, null);
        c cVar = this.f13051e;
        d dVarA = cVar.a();
        if (kotlin.jvm.internal.o.b(dVarA != null ? dVarA.getRenderTarget() : null, it)) {
            this.f13052f.a(cVar);
        } else {
            m2.e("MicroMsg.MTR.RenderTargetHolder", "bindOutputView: not current surface", null);
        }
        return f0.f319900a;
    }
}
