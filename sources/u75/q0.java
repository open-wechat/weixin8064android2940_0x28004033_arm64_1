package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPRenderFlutterFeature;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f371125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f371126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f371125d = r0Var;
        this.f371126e = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f371125d, this.f371126e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ILinkVoIPRenderFlutterFeature iLinkVoIPRenderFlutterFeature = this.f371125d.f371143a;
        o0 o0Var = this.f371126e;
        iLinkVoIPRenderFlutterFeature.updateTextureInfo(o0Var.f371068a, o0Var.f371069b / o0Var.f371070c, o0Var.f371071d, p0.f371111d);
        return oh5.f0.f319900a;
    }
}
