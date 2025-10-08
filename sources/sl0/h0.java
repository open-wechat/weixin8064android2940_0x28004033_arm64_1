package sl0;

import android.view.Surface;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357113d;

    /* renamed from: e */
    public final /* synthetic */ m0 f357114e;

    /* renamed from: f */
    public final /* synthetic */ Surface f357115f;

    /* renamed from: g */
    public final /* synthetic */ Integer f357116g;

    /* renamed from: h */
    public final /* synthetic */ Integer f357117h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(m0 m0Var, Surface surface, Integer num, Integer num2, Continuation continuation) {
        super(2, continuation);
        this.f357114e = m0Var;
        this.f357115f = surface;
        this.f357116g = num;
        this.f357117h = num2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f357114e, this.f357115f, this.f357116g, this.f357117h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357113d;
        m0 m0Var = this.f357114e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ql0.x xVarK = m0Var.k();
            this.f357113d = 1;
            Surface surface = this.f357115f;
            Integer num = this.f357116g;
            Integer num2 = this.f357117h;
            xVarK.getClass();
            if (xVarK.m("bindSurface", new ql0.f(surface, xVarK, num, num2, null), this) == aVar) {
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
            cameraReportStructA.f52858x = cameraReportStructA.b("ScreenViewType", "surface", true);
        }
        return oh5.f0.f319900a;
    }
}
