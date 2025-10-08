package ql0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x f337960d;

    /* renamed from: e */
    public final /* synthetic */ int f337961e;

    /* renamed from: f */
    public final /* synthetic */ int f337962f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f337960d = xVar;
        this.f337961e = i16;
        this.f337962f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f337960d, this.f337961e, this.f337962f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dm0.a aVar2 = dm0.a.f214982a;
        int i16 = this.f337960d.f337966d;
        int i17 = this.f337961e;
        int i18 = this.f337962f;
        CameraReportStruct cameraReportStructA = aVar2.a(i16);
        if (cameraReportStructA != null) {
            cameraReportStructA.f52844j = i17;
            cameraReportStructA.f52845k = i18;
        }
        m2.j("MicroMsg.Camera.GLEnvBuilder", "setCameraSize:[" + this.f337961e + ' ' + this.f337962f + ']', null);
        x xVar = this.f337960d;
        xVar.f337982w = true;
        am0.k kVar = xVar.f337972m;
        int i19 = this.f337961e;
        int i26 = this.f337962f;
        kVar.getClass();
        m2.j("MicroMsg.Camera.CameraKitModel", "updateCameraSize >> width:" + i19 + ", height:" + i26 + "  origin >> " + kVar, null);
        kVar.f4315b.f4312a = i19;
        kVar.f4315b.f4313b = i26;
        kVar.a();
        x xVar2 = this.f337960d;
        lm0.c cVar = xVar2.f337969g;
        if (cVar != null) {
            int i27 = this.f337961e;
            int i28 = this.f337962f;
            cVar.f298751m = i27;
            cVar.f298752n = i28;
        }
        if (xVar2.f337984y != 1) {
            m2.j("MicroMsg.Camera.GLEnvBuilder", "updateInputSize >> camerax set default >> " + this.f337961e + ", " + this.f337962f, null);
            x xVar3 = this.f337960d;
            SurfaceTexture surfaceTexture = xVar3.f337970h;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(xVar3.f337972m.f4315b.f4312a, this.f337960d.f337972m.f4315b.f4313b);
            }
        }
        return f0.f319900a;
    }
}
