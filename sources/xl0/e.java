package xl0;

import android.hardware.camera2.CameraDevice;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f424605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f424606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CameraDevice cameraDevice, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f424605d = cameraDevice;
        this.f424606e = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f424605d, this.f424606e, continuation);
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
        StringBuilder sb6 = new StringBuilder("sessionCallback onDisconnected ");
        CameraDevice cameraDevice = this.f424605d;
        sb6.append(cameraDevice.hashCode());
        m2.e("MicroMsg.Camera.Camera2Impl", sb6.toString(), null);
        cameraDevice.close();
        this.f424606e.K();
        return f0.f319900a;
    }
}
