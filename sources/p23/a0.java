package p23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323777e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(r0 r0Var, int i16) {
        super(0);
        this.f323776d = r0Var;
        this.f323777e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        oh5.f0 f0Var3;
        pk0.l0 l0Var;
        pk0.k0 k0VarA;
        oh5.f0 f0Var4;
        MBBuildConfig mBBuildConfig = this.f323776d.f323885f;
        j23.n nVar = mBBuildConfig != null ? mBBuildConfig.f139137q : null;
        oh5.f0 f0Var5 = oh5.f0.f319900a;
        int i16 = this.f323777e;
        if (nVar != null) {
            j23.o oVar = nVar instanceof j23.o ? (j23.o) nVar : null;
            if (oVar != null) {
                lk0.a0 a0Var = (lk0.a0) oVar;
                m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onCanvasViewSurfaceAvailable id[" + i16 + ']', null);
                pk0.j0 j0VarN = a0Var.n();
                if (j0VarN == null || (l0Var = j0VarN.f327890m) == null || (k0VarA = l0Var.a(i16)) == null) {
                    f0Var3 = null;
                } else {
                    k0VarA.f327916m = true;
                    if (k0VarA.f327915l) {
                        pk0.j0 j0VarN2 = a0Var.n();
                        nk0.x xVarM = j0VarN2 != null ? j0VarN2.M(i16) : null;
                        m2.s("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "firstFrame before available, redraw " + i16 + ' ' + xVarM, null);
                        if (xVarM != null) {
                            xVarM.f();
                            f0Var4 = f0Var5;
                        } else {
                            f0Var4 = null;
                        }
                        if (f0Var4 == null) {
                            k0VarA.f327913j = true;
                        }
                    }
                    f0Var3 = f0Var5;
                }
                if (f0Var3 == null) {
                    m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onCanvasViewSurfaceAvailable but canvas not found? " + i16, null);
                }
            }
        } else {
            j23.c0 c0Var = mBBuildConfig != null ? mBBuildConfig.f139136p : null;
            j23.d0 d0Var = c0Var instanceof j23.d0 ? (j23.d0) c0Var : null;
            if (d0Var != null) {
                pk0.j0 j0Var = (pk0.j0) d0Var;
                m2.j(j0Var.O(), "onCanvasViewSurfaceAvailable canvasId:" + i16, null);
                pk0.k0 k0VarA2 = j0Var.f327890m.a(i16);
                if (k0VarA2 != null) {
                    k0VarA2.f327916m = true;
                    if (k0VarA2.f327915l) {
                        nk0.x xVarM2 = j0Var.M(i16);
                        m2.j(j0Var.O(), "firstFrame before available, redraw " + i16 + ' ' + xVarM2, null);
                        if (xVarM2 != null) {
                            xVarM2.f();
                            f0Var2 = f0Var5;
                        } else {
                            f0Var2 = null;
                        }
                        if (f0Var2 == null) {
                            k0VarA2.f327913j = true;
                        }
                    }
                    if (k0VarA2.f327914k) {
                        k0VarA2.f327914k = false;
                        nk0.x xVarM3 = j0Var.M(i16);
                        m2.j(j0Var.O(), "onCanvasViewSurfaceAvailable canvas.surfaceDestroyNeedRedraw, redraw " + i16 + ' ' + xVarM3, null);
                        if (xVarM3 != null) {
                            xVarM3.f();
                        }
                    }
                    f0Var = f0Var5;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.s(j0Var.O(), "onCanvasViewSurfaceAvailable but canvas not found? " + i16, null);
                }
            }
        }
        return f0Var5;
    }
}
