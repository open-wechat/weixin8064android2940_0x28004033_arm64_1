package xl0;

import android.hardware.camera2.CameraCaptureSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f424632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f424633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f424634f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, CameraCaptureSession cameraCaptureSession, Continuation continuation) {
        super(2, continuation);
        this.f424633e = sVar;
        this.f424634f = cameraCaptureSession;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f424633e, this.f424634f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424632d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar = this.f424633e;
            sVar.f424649y = this.f424634f;
            this.f424632d = 1;
            if (s.I(sVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
