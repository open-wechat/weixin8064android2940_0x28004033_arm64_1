package jr0;

import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ z7 f282791d;

    /* renamed from: e */
    public final /* synthetic */ MJCamSegmentationDesc f282792e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(z7 z7Var, MJCamSegmentationDesc mJCamSegmentationDesc, Continuation continuation) {
        super(2, continuation);
        this.f282791d = z7Var;
        this.f282792e = mJCamSegmentationDesc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f282791d, this.f282792e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.f(null, new m5(this.f282791d, null), 1, null);
        v vVar = this.f282791d.f283111s;
        v vVar2 = v.f282944f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (vVar == vVar2 || this.f282791d.f283111s == v.f282946h) {
            kotlinx.coroutines.l.f(null, new n5(this.f282791d, this.f282792e, null), 1, null);
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setExposureCheck >> but state is " + this.f282791d.f283111s, null);
        return f0Var;
    }
}
