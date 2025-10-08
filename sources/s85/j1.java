package s85;

import com.tencent.pigeon.voipmp.VoIPMPV2DeviceFlutterApi;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(int i16, Continuation continuation) {
        super(2, continuation);
        this.f353909d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f353909d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        VoIPMPV2DeviceFlutterApi voIPMPV2DeviceFlutterApi;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q0 q0Var = s1.f353986h;
        if (q0Var != null && (voIPMPV2DeviceFlutterApi = q0Var.f353969d) != null) {
            int i16 = this.f353909d;
            voIPMPV2DeviceFlutterApi.onLocalUiOrientationChanged(i16, new i1(i16));
        }
        return oh5.f0.f319900a;
    }
}
