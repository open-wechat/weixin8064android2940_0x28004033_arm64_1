package sl0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f357186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f357186e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f357186e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Float fA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357185d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f0 f0Var2 = this.f357186e;
            vl0.i iVar = f0Var2.f357097e;
            boolean z16 = false;
            if (iVar != null && ((vl0.f) iVar).f384197n.f4303f) {
                z16 = true;
            }
            if (!z16) {
                m2.e("MicroMsg.Camera.CameraKit", "camera is not previewing,ignore onZoomOut", null);
                return f0Var;
            }
            m2.j("MicroMsg.Camera.CameraKit", "onZoomOut", null);
            vl0.i iVar2 = f0Var2.f357097e;
            if (iVar2 != null && (fA = iVar2.a()) != null) {
                float fFloatValue = fA.floatValue();
                i2 i2Var = f0Var2.f357103u;
                em0.g gVar = em0.g.f222067i;
                Bundle bundle = new Bundle();
                bundle.putFloat("camera_float_1", fFloatValue);
                oh5.l lVar = new oh5.l(gVar, bundle);
                this.f357185d = 1;
                ((g3) i2Var).emit(lVar, this);
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
