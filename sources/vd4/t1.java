package vd4;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t1 implements com.tencent.mm.plugin.voip.model.g {

    /* renamed from: a */
    public final /* synthetic */ x1 f381131a;

    public t1(x1 x1Var) {
        this.f381131a = x1Var;
    }

    public void a(Surface encoderSurface) {
        q qVar;
        Object obj;
        c0 c0Var;
        kotlin.jvm.internal.o.g(encoderSurface, "encoderSurface");
        m2.j("MicroMsg.VoipWindowsSurfaceRenderer", "onEncoderSurfaceRelease:" + encoderSurface.hashCode(), null);
        x1 x1Var = this.f381131a;
        h hVar = x1Var.f381150e;
        if (hVar == null || (qVar = hVar.f381068i) == null || (obj = qVar.f381114b) == null || !kotlin.jvm.internal.o.b(obj, encoderSurface) || (c0Var = x1Var.f381147b) == null) {
            return;
        }
        c0.c(c0Var, qVar, null, 2, null);
    }
}
