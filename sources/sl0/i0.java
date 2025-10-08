package sl0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f357128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f357129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f357130g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer f357131h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var, SurfaceTexture surfaceTexture, Integer num, Integer num2, Continuation continuation) {
        super(2, continuation);
        this.f357128e = m0Var;
        this.f357129f = surfaceTexture;
        this.f357130g = num;
        this.f357131h = num2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f357128e, this.f357129f, this.f357130g, this.f357131h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357127d;
        m0 m0Var = this.f357128e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ql0.x xVarK = m0Var.k();
            this.f357127d = 1;
            xVarK.getClass();
            if (xVarK.m("bindSurface", new ql0.f(new Surface(this.f357129f), xVarK, this.f357130g, this.f357131h, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(m0Var.f357096d);
        if (cameraReportStructA != null) {
            cameraReportStructA.f52858x = cameraReportStructA.b("ScreenViewType", "texture", true);
        }
        return oh5.f0.f319900a;
    }
}
