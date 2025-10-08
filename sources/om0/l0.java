package om0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r0 f320751d;

    /* renamed from: e */
    public final /* synthetic */ pm0.d f320752e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(r0 r0Var, pm0.d dVar) {
        super(1);
        this.f320751d = r0Var;
        this.f320752e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        boolean z16;
        boolean z17;
        im0.g gVar;
        im0.g mVar;
        SurfaceTexture surfaceTexture;
        SurfaceTexture surfaceTexture2;
        k kVar;
        um0.h hVar;
        jm0.w wVar;
        if (!((Boolean) obj).booleanValue()) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxGLInitFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 18L, 1L);
        }
        r0 r0Var = this.f320751d;
        if (r0Var.f320787l && (kVar = r0Var.F) != null && (hVar = kVar.f320730e) != null && (wVar = r0Var.D) != null) {
            pm0.d dVar = this.f320752e;
            lm0.c cVarG = dVar.g();
            wVar.c(hVar, cVarG != null ? cVarG.f298746e : 0, dVar.f328711c, dVar.f328712d);
        }
        j0 j0Var = new j0(r0Var);
        i0 i0Var = new i0(r0Var);
        k kVar2 = r0Var.F;
        if (kVar2 != null) {
            kVar2.f320742q = new d0(r0Var);
        }
        k0 k0Var = new k0(r0Var);
        try {
            if (eo.h.c(23)) {
                long j16 = r0Var.f320801z;
                long j17 = r0Var.A;
                km0.a aVar = r0Var.G;
                k kVar3 = r0Var.F;
                kotlin.jvm.internal.o.d(kVar3);
                if (kVar3.f320733h == null) {
                    pm0.c cVar = kVar3.f320726a;
                    synchronized (cVar) {
                        surfaceTexture2 = cVar.f328717i;
                    }
                    kVar3.f320733h = surfaceTexture2;
                }
                mVar = new im0.o(j16, j17, aVar, new Surface(kVar3.f320733h), r0Var.f320786k, r0Var.f320788m, new f0(i0Var, j0Var, k0Var, r0Var));
            } else {
                long j18 = r0Var.f320801z;
                long j19 = r0Var.A;
                km0.a aVar2 = r0Var.G;
                k kVar4 = r0Var.F;
                kotlin.jvm.internal.o.d(kVar4);
                if (kVar4.f320733h == null) {
                    pm0.c cVar2 = kVar4.f320726a;
                    synchronized (cVar2) {
                        surfaceTexture = cVar2.f328717i;
                    }
                    kVar4.f320733h = surfaceTexture;
                }
                mVar = new im0.m(j18, j19, aVar2, new Surface(kVar4.f320733h), r0Var.f320786k, r0Var.f320788m, new h0(i0Var, j0Var, k0Var, r0Var));
            }
            r0Var.B = mVar;
            i16 = 1;
            z16 = false;
        } catch (Exception e16) {
            m2.n(r0Var.f320795t, e16, "init decoder error", new Object[0]);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxH264DecoderInitFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 17L, 1L);
            i16 = 1;
            z16 = false;
            r0Var.i(true, false);
        }
        int i17 = r0Var.f320800y - 1;
        int i18 = r0Var.f320786k;
        if (i16 <= i18 && i18 <= i17) {
            z16 = true;
        }
        if (!z16 || (gVar = r0Var.B) == null) {
            z17 = true;
        } else {
            int iCeil = (int) Math.ceil(r0 / i18);
            m2.j(gVar.f270878e, "setFrameDropInterval: " + iCeil, null);
            if (iCeil > 1) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameDropBiggerThanOne", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 82L, 1L);
                z17 = true;
            } else {
                z17 = true;
            }
        }
        r0Var.M = z17;
        if (r0Var.N) {
            r0Var.b();
        }
        return oh5.f0.f319900a;
    }
}
