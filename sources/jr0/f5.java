package jr0;

import com.tencent.maas.camstudio.MJExposureCheckParams;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJExposureCheckParams f282575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.e0 f282576f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(z7 z7Var, MJExposureCheckParams mJExposureCheckParams, com.tencent.maas.camstudio.e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f282574d = z7Var;
        this.f282575e = mJExposureCheckParams;
        this.f282576f = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f282574d, this.f282575e, this.f282576f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setExposureCheck", null);
        zj0.p0 p0Var = this.f282574d.H;
        if (p0Var == null) {
            return null;
        }
        p0Var.s0(this.f282575e, this.f282576f);
        return oh5.f0.f319900a;
    }
}
