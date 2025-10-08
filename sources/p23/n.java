package p23;

import android.view.Surface;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r0 r0Var, int i16) {
        super(0);
        this.f323852d = r0Var;
        this.f323853e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f323852d.f323899t, "canvas view remove " + this.f323853e, null);
        r0 r0Var = this.f323852d;
        MBBuildConfig mBBuildConfig = r0Var.f323885f;
        j23.n nVar = mBBuildConfig != null ? mBBuildConfig.f139137q : null;
        j23.l lVar = mBBuildConfig != null ? mBBuildConfig.f139138r : null;
        if (nVar != null) {
            c43.g gVar = (c43.g) r0Var.f323890k.remove(Integer.valueOf(this.f323853e));
            if (gVar != null) {
                gVar.f19524e.post(new c43.a(gVar));
            }
        } else if (lVar != null) {
            int i16 = this.f323853e;
            t91.r0 r0Var2 = (t91.r0) lVar;
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasViewDestroy canvasId: " + i16, null);
            t91.o0 o0Var = (t91.o0) t91.x0.f362720J.remove(Integer.valueOf(i16));
            String str = (String) t91.x0.L.remove(Integer.valueOf(i16));
            synchronized (r0Var2) {
                kotlin.jvm.internal.m0.c(t91.x0.K).remove(str);
            }
            if (o0Var != null) {
                ((Surface) ((oh5.n) o0Var.f362674d).getValue()).release();
                o0Var.f362671a.release();
            }
        } else {
            MBSurfaceStub mBSurfaceStub = (MBSurfaceStub) r0Var.f323889j.remove(Integer.valueOf(this.f323853e));
            if (mBSurfaceStub != null) {
                r0 r0Var3 = this.f323852d;
                r0Var3.x(new m(r0Var3, this.f323853e, mBSurfaceStub));
            }
        }
        return oh5.f0.f319900a;
    }
}
