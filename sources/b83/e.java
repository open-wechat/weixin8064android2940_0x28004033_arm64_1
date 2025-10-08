package b83;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f13049e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, c cVar) {
        super(1);
        this.f13048d = str;
        this.f13049e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MTR.RenderTargetHolder", "onSurfaceTextureAvailable " + this.f13048d + ' ' + it, null);
        d dVarA = this.f13049e.a();
        if (kotlin.jvm.internal.o.b(dVarA != null ? dVarA.getRenderTarget() : null, it)) {
            m2.j("MicroMsg.MTR.RenderTargetHolder", "bindOutputView: set inUse", null);
            this.f13049e.f13047e = true;
        }
        return f0.f319900a;
    }
}
