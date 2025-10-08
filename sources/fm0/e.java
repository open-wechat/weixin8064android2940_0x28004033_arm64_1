package fm0;

import android.util.Range;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f231624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraFocusAndMeteringView f231625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f231626f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f231627g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(oh5.l lVar, CameraFocusAndMeteringView cameraFocusAndMeteringView, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f231624d = lVar;
        this.f231625e = cameraFocusAndMeteringView;
        this.f231626f = f16;
        this.f231627g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f231624d, this.f231625e, this.f231626f, this.f231627g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.l lVar = this.f231624d;
        if (lVar != null) {
            Range range = (Range) lVar.f319907d;
            CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f231625e;
            cameraFocusAndMeteringView.f64882p = range;
            int iIntValue = ((Number) lVar.f319908e).intValue();
            cameraFocusAndMeteringView.f64883q = iIntValue;
            cameraFocusAndMeteringView.f64884r = iIntValue;
            Range range2 = cameraFocusAndMeteringView.f64882p;
            if (range2 != null) {
                float f16 = cameraFocusAndMeteringView.f64878i;
                o.d(range2);
                int iIntValue2 = ((Number) range2.getUpper()).intValue();
                Range range3 = cameraFocusAndMeteringView.f64882p;
                o.d(range3);
                o.f(range3.getLower(), "getLower(...)");
                cameraFocusAndMeteringView.f64879m = f16 / ((iIntValue2 - ((Number) r2).intValue()) / 2.0f);
                i iVar = cameraFocusAndMeteringView.f64877h;
                float f17 = this.f231626f;
                float f18 = this.f231627g;
                if (iVar != null) {
                    iVar.b(f17, f18, cameraFocusAndMeteringView.a());
                }
                b bVar = cameraFocusAndMeteringView.f64873d;
                if (bVar != null) {
                    ((CameraKitView) bVar).m(f17, f18);
                }
            }
        }
        return f0.f319900a;
    }
}
