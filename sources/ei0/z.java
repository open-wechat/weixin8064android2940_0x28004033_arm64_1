package ei0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(v0 v0Var) {
        super(1);
        this.f221527d = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCore", "startPreviewToRemote onViewCreated", null);
        v0 v0Var = this.f221527d;
        v0Var.f221499r.b(surfaceTexture, v0Var.J());
        return oh5.f0.f319900a;
    }
}
