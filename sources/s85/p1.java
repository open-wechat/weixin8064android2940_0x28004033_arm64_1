package s85;

import com.tencent.pigeon.voipmp.VoIPMPV2DeviceFlutterApi;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f353967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f353967d = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f353967d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p1 p1Var = (p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        VoIPMPV2DeviceFlutterApi voIPMPV2DeviceFlutterApi;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q0 q0Var = s1.f353986h;
        if (q0Var != null && (voIPMPV2DeviceFlutterApi = q0Var.f353969d) != null) {
            boolean z16 = this.f353967d;
            voIPMPV2DeviceFlutterApi.onSystemRotateLockedChanged(z16, new o1(z16));
        }
        return oh5.f0.f319900a;
    }
}
