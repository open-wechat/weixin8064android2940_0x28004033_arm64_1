package s85;

import com.tencent.pigeon.voipmp.VoIPMPV2DeviceFlutterApi;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(int i16, Continuation continuation) {
        super(2, continuation);
        this.f353900d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f353900d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h1 h1Var = (h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        VoIPMPV2DeviceFlutterApi voIPMPV2DeviceFlutterApi;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q0 q0Var = s1.f353986h;
        if (q0Var != null && (voIPMPV2DeviceFlutterApi = q0Var.f353969d) != null) {
            int i16 = this.f353900d;
            voIPMPV2DeviceFlutterApi.onDevicePhysicalOrientationChanged(i16, new g1(i16));
        }
        return oh5.f0.f319900a;
    }
}
