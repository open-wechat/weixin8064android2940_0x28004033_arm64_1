package tw2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f367521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(p0 p0Var) {
        super(1);
        this.f367521d = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        p0 p0Var = this.f367521d;
        if (surfaceTexture != null) {
            m2.j("MicroMsg.GameLiveMainRenderMgrService", "get surface", null);
            p0Var.a(new Surface(surfaceTexture));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.GameLiveMainRenderMgrService", "renderMgr get surfaceTexture is null", null);
            p0Var.a(null);
        }
        return f0Var2;
    }
}
