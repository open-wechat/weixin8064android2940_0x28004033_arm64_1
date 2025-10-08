package ql0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f337924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(x xVar) {
        super(1);
        this.f337924d = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x xVar = this.f337924d;
        c0 c0Var = xVar.f337977r;
        di5.a aVar = c0Var.f337920a;
        if (aVar != null) {
            aVar.invoke();
        }
        c0Var.f337920a = null;
        rl0.c.f346827a.b();
        CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(xVar.f337966d);
        if (cameraReportStructA != null) {
            if (cameraReportStructA.f52849o <= 0) {
                cameraReportStructA.f52849o = System.currentTimeMillis();
            }
            cameraReportStructA.f52854t++;
        }
        xVar.l(new d(xVar, null));
        return f0.f319900a;
    }
}
