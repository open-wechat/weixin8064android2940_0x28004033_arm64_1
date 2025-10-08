package ri0;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import wm4.k4;

/* loaded from: classes13.dex */
public class j1 extends pm0.e {
    public boolean A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public IWeJsonMessageCallback H;
    public x1 I;

    /* renamed from: J, reason: collision with root package name */
    public final FloatBuffer f346187J;
    public final FloatBuffer K;
    public b L;
    public int M;
    public di5.l N;
    public di5.l O;
    public e4 P;
    public int Q;
    public boolean R;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f346188t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f346189u;

    /* renamed from: v, reason: collision with root package name */
    public s0 f346190v;

    /* renamed from: w, reason: collision with root package name */
    public o0 f346191w;

    /* renamed from: x, reason: collision with root package name */
    public lm0.c f346192x;

    /* renamed from: y, reason: collision with root package name */
    public a2 f346193y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f346194z;

    public j1(boolean z16, boolean z17, boolean z18) {
        super(2, 0, 2, null);
        this.f346188t = z16;
        this.f346189u = z18;
        this.f346194z = true;
        um0.g gVar = um0.i.f374260a;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        kotlin.jvm.internal.o.f(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.f346187J = floatBufferAsFloatBuffer;
        um0.g gVar2 = um0.i.f374260a;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        kotlin.jvm.internal.o.f(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.K = floatBufferAsFloatBuffer2;
        this.Q = 1;
    }

    @Override // pm0.c
    public rm0.a f() {
        this.I = w();
        rm0.a fVar = this.f346188t ? new rm0.f(this.f328709a, this.f328710b, this.D, this.E, this.f328713e, this.f328714f) : new rm0.c(this.f328709a, this.f328710b, this.D, this.E, this.f328713e, this.f328714f);
        if (this.f346189u) {
            fVar.f346943m = new g1(this);
        }
        return fVar;
    }

    @Override // pm0.c
    public lm0.c g() {
        lm0.c cVar = this.f346192x;
        if (cVar != null) {
            int i16 = this.F;
            int i17 = this.G;
            cVar.f298751m = i16;
            cVar.f298752n = i17;
        }
        return cVar;
    }

    @Override // pm0.c
    public void m(boolean z16) {
        m2.j("MicroMsg.LiveTexEditRenderer", "mirror mirrorMode:" + this.Q + " mirror:" + z16, null);
        o0 o0Var = this.f346191w;
        if (o0Var != null) {
            o0Var.f346946p = false;
        }
        super.m(false);
        if (this.f346189u) {
            this.R = z16;
            return;
        }
        x1 x1Var = this.I;
        if (x1Var != null) {
            m2.j("MicroMsg.LiveYTFaceBeautyRendererProgram", "setMirror " + z16, null);
            x1Var.f346276h = z16;
            c cVar = x1Var.f346271c;
            if (cVar != null) {
                m2.j("MicroMsg.LiveFilterProcessTex", "setMirror " + z16, null);
                cVar.f346132h = z16;
            }
        }
    }

    @Override // pm0.c
    public void n(boolean z16) {
        super.n(z16);
        lm0.c cVar = this.f346192x;
        if (cVar != null) {
            cVar.close();
        }
        s0 s0Var = this.f346190v;
        if (s0Var != null) {
            s0Var.n();
        }
        o0 o0Var = this.f346191w;
        if (o0Var != null) {
            o0Var.n();
        }
        x1 x1Var = this.I;
        if (x1Var != null) {
            rm0.e eVar = x1Var.f346272d;
            if (eVar != null) {
                eVar.n();
            }
            lm0.c cVar2 = x1Var.f346270b;
            if (cVar2 != null) {
                cVar2.close();
            }
            c cVar3 = x1Var.f346271c;
            if (cVar3 != null) {
                m2.j("MicroMsg.LiveFilterProcessTex", "clear %s %d", cVar3, Long.valueOf(Thread.currentThread().getId()));
                try {
                    lm0.c cVar4 = cVar3.f346127c;
                    if (cVar4 != null) {
                        cVar4.close();
                    }
                    lc0.y yVar = cVar3.f346130f;
                    if (yVar != null) {
                        ((k4) yVar).o();
                        cVar3.f346130f = null;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.LiveFilterProcessTex", e16, "clear error: %s", e16.getMessage());
                }
            }
            GLES20.glDeleteProgram(x1Var.f346273e);
        }
        a2 a2Var = this.f346193y;
        if (a2Var != null) {
            a2Var.b();
        }
        e4 e4Var = this.P;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.P;
        if (e4Var2 != null) {
            e4Var2.quit();
        }
    }

    @Override // pm0.c, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        this.D = i16;
        this.E = i17;
        o0 o0Var = this.f346191w;
        if (o0Var != null) {
            o0Var.u(i16, i17);
        }
        v();
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.f346945o = true;
        }
        x("onSurfaceChanged");
        o0 o0Var2 = this.f346191w;
        if (o0Var2 != null) {
            o0Var2.M++;
        }
        s0 s0Var = this.f346190v;
        if (s0Var != null) {
            s0Var.X++;
        }
    }

    @Override // pm0.c, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        super.onSurfaceCreated(gl10, eGLConfig);
        o0 o0Var = new o0(this.f328709a, this.f328710b, this.D, this.E);
        if (this.f346189u) {
            o0Var.f346943m = h1.f346164d;
        }
        this.f346191w = o0Var;
        x("onSurfaceCreated");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021b  */
    @Override // pm0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri0.j1.p():void");
    }

    @Override // pm0.c
    public void r(int i16) {
        super.r(i16);
        v();
        x("setRotate(" + i16 + ')');
    }

    @Override // pm0.c
    public void t(int i16, int i17) {
        o0 o0Var = this.f346191w;
        if (o0Var != null) {
            o0Var.u(i16, i17);
        }
    }

    @Override // pm0.c
    public void u(int i16, int i17) {
        super.u(i16, i17);
        v();
    }

    public final void v() {
        int i16;
        int i17 = this.D;
        if (i17 <= 0 || (i16 = this.f328709a) <= 0) {
            return;
        }
        int i18 = this.f328722n;
        boolean z16 = i18 == 90 || i18 == 270;
        int i19 = z16 ? this.f328710b : i16;
        this.F = i19;
        if (!z16) {
            i16 = this.f328710b;
        }
        this.G = i16;
        float f16 = i17 / i19;
        int i26 = this.E;
        float f17 = i26 / i16;
        if (f16 < f17) {
            this.B = i19 - (i19 - ((int) (i17 / f17)));
            this.C = i16;
        } else if (f16 > f17) {
            this.C = i16 - (i16 - ((int) (i26 / f16)));
            this.B = i19;
        } else {
            this.C = i16;
            this.B = i19;
        }
        m2.j("MicroMsg.LiveTexEditRenderer", "calculate crop texture width:" + this.B + " height:" + this.C, null);
        super.t(this.F, this.G);
        z(this.f346190v, this.f328711c, this.f328712d);
        o0 o0Var = this.f346191w;
        if (o0Var != null) {
            o0Var.w(this.F, this.G);
        }
    }

    public x1 w() {
        lc0.y yVar;
        x1 x1Var = new x1(this.f346189u);
        IWeJsonMessageCallback iWeJsonMessageCallback = this.H;
        x1Var.f346277i = iWeJsonMessageCallback;
        c cVar = x1Var.f346271c;
        if (cVar != null && (yVar = cVar.f346130f) != null) {
            ((k4) yVar).F(iWeJsonMessageCallback);
        }
        return x1Var;
    }

    public final void x(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" outputSize(TextureView):(");
        sb6.append(this.D);
        sb6.append(',');
        sb6.append(this.E);
        sb6.append("),flipTextureSize:(");
        sb6.append(this.F);
        sb6.append(',');
        sb6.append(this.G);
        sb6.append("),textureSize:(");
        sb6.append(this.f328709a);
        sb6.append(',');
        sb6.append(this.f328710b);
        sb6.append("),cropSize:(");
        sb6.append(this.B);
        sb6.append(',');
        sb6.append(this.C);
        sb6.append(")\nLiveTexEditRenderer drawSize:(");
        sb6.append(this.f328711c);
        sb6.append(',');
        sb6.append(this.f328712d);
        sb6.append("),textureSize:(");
        sb6.append(this.f328709a);
        sb6.append(',');
        sb6.append(this.f328710b);
        sb6.append(")\nGLTextureRenderProc drawSize:(");
        rm0.a aVar = this.f328715g;
        sb6.append(aVar != null ? aVar.k() : null);
        sb6.append("),textureSize:(");
        rm0.a aVar2 = this.f328715g;
        sb6.append(aVar2 != null ? aVar2.l() : null);
        sb6.append(")\nblendRender drawSize:(");
        s0 s0Var = this.f346190v;
        sb6.append(s0Var != null ? s0Var.k() : null);
        sb6.append("),textureSize:(");
        s0 s0Var2 = this.f346190v;
        sb6.append(s0Var2 != null ? s0Var2.l() : null);
        sb6.append(")\nscreenRender drawSize:(");
        o0 o0Var = this.f346191w;
        sb6.append(o0Var != null ? o0Var.k() : null);
        sb6.append("),textureSize:(");
        o0 o0Var2 = this.f346191w;
        sb6.append(o0Var2 != null ? o0Var2.l() : null);
        sb6.append(')');
        m2.j("MicroMsg.LiveTexEditRenderer", sb6.toString(), null);
    }

    public final void y(b bVar) {
        c cVar;
        StringBuilder sb6 = new StringBuilder("updateFilterConfig filterConfig:");
        sb6.append(bVar != null ? bVar.toString() : null);
        m2.j("MicroMsg.LiveTexEditRenderer", sb6.toString(), null);
        if (bVar != null) {
            this.L = bVar;
            x1 x1Var = this.I;
            if (x1Var == null || (cVar = x1Var.f346271c) == null) {
                return;
            }
            boolean z16 = bVar.f346118c >= 0 && w6.k(bVar.f346117b);
            m2.j("MicroMsg.LiveFilterProcessTex", "updateFilterConfig, needFilter:" + z16 + ", [" + bVar.f346118c + ", " + bVar.f346117b + ']', null);
            if (!z16) {
                lc0.y yVar = cVar.f346130f;
                kotlin.jvm.internal.o.d(yVar);
                lc0.y.b(yVar, null, 0.0f, 2, null);
            } else {
                lc0.y yVar2 = cVar.f346130f;
                kotlin.jvm.internal.o.d(yVar2);
                lc0.y.b(yVar2, null, 0.0f, 2, null);
                lc0.y yVar3 = cVar.f346130f;
                kotlin.jvm.internal.o.d(yVar3);
                ((k4) yVar3).h(bVar.f346117b, bVar.f346118c / 100.0f);
            }
        }
    }

    public final void z(rm0.a aVar, int i16, int i17) {
        if (aVar != null) {
            if (i16 > i17) {
                aVar.s(0);
                aVar.j(true);
                aVar.u(i16, i17);
                aVar.t(i16, i17);
                return;
            }
            aVar.s(0);
            aVar.j(true);
            aVar.u(i16, i17);
            aVar.t(i16, i17);
        }
    }
}
