package p23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323795e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r0 r0Var, int i16) {
        super(0);
        this.f323794d = r0Var;
        this.f323795e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        MBBuildConfig mBBuildConfig = this.f323794d.f323885f;
        j23.n nVar = mBBuildConfig != null ? mBBuildConfig.f139137q : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (nVar == null) {
            j23.c0 c0Var = mBBuildConfig != null ? mBBuildConfig.f139136p : null;
            j23.d0 d0Var = c0Var instanceof j23.d0 ? (j23.d0) c0Var : null;
            if (d0Var != null) {
                pk0.j0 j0Var = (pk0.j0) d0Var;
                String strO = j0Var.O();
                StringBuilder sb6 = new StringBuilder("onCanvasViewSurfaceDestroy canvasId:");
                int i16 = this.f323795e;
                sb6.append(i16);
                m2.j(strO, sb6.toString(), null);
                pk0.k0 k0VarA = j0Var.f327890m.a(i16);
                if (k0VarA != null) {
                    k0VarA.f327914k = true;
                    m2.j(j0Var.O(), "onCanvasViewSurfaceDestroy canvasId:" + i16 + " surfaceDestroyNeedRedraw", null);
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.s(j0Var.O(), "onCanvasViewSurfaceDestroy but canvas not found? " + i16, null);
                }
            }
        } else if (nVar instanceof j23.o) {
        }
        return f0Var2;
    }
}
