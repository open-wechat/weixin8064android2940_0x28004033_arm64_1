package om0;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r0 f320692d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r0 r0Var) {
        super(1);
        this.f320692d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws InterruptedException {
        di5.a aVar;
        if (!((Boolean) obj).booleanValue()) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameDrawFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 19L, 1L);
        }
        r0 r0Var = this.f320692d;
        r0Var.Z++;
        r0Var.f320777f0 = true;
        m2.j(this.f320692d.f320795t, "onFrameDraw, drawFrameCount:" + this.f320692d.Z + ", encodeFrameCount:" + this.f320692d.Y + ", isDecodeEnd:" + this.f320692d.f320775e0, null);
        w0 w0Var = this.f320692d.Q;
        if (w0Var != null && (aVar = w0Var.f320834o) != null) {
            ((t0) aVar).invoke();
        }
        r0 r0Var2 = this.f320692d;
        if (r0Var2.f320787l) {
            GLES20.glFinish();
            r0 r0Var3 = this.f320692d;
            jm0.w wVar = r0Var3.D;
            if (wVar != null) {
                k kVar = r0Var3.F;
                wVar.b(kVar != null ? kVar.f320746u : 0L);
            }
            r0 r0Var4 = this.f320692d;
            jm0.w wVar2 = r0Var4.D;
            r0Var4.Y = wVar2 != null ? wVar2.f281029o : 0;
            r0.e(this.f320692d);
        } else {
            jm0.b bVar = r0Var2.C;
            if (bVar != null) {
                bVar.a(0L);
            }
        }
        im0.g gVar = this.f320692d.B;
        if (gVar != null) {
            gVar.d(false);
        }
        return oh5.f0.f319900a;
    }
}
