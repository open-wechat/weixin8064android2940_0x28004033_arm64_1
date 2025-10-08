package xl0;

import android.hardware.camera2.CameraDevice;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f424609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f424610e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f424611f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CameraDevice cameraDevice, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f424610e = cameraDevice;
        this.f424611f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f424610e, this.f424611f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424609d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("sessionCallback onOpened ");
            CameraDevice cameraDevice = this.f424610e;
            sb6.append(cameraDevice.hashCode());
            m2.j("MicroMsg.Camera.Camera2Impl", sb6.toString(), null);
            s sVar = this.f424611f;
            sVar.f424647w = cameraDevice;
            this.f424609d = 1;
            if (s.J(sVar, this) == aVar) {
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
