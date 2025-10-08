package jr0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MJTime f282806d;

    /* renamed from: e */
    public final /* synthetic */ MJTime f282807e;

    /* renamed from: f */
    public final /* synthetic */ z7 f282808f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(MJTime mJTime, MJTime mJTime2, z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282806d = mJTime;
        this.f282807e = mJTime2;
        this.f282808f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f282806d, this.f282807e, this.f282808f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "ReachToRecordMaxTime lastFrameTime:" + this.f282806d.toSeconds() + " maxRecordingDuration:" + this.f282807e.toSeconds(), null);
        ((ShootComposingPluginLayout) this.f282808f.f283094d).J0(true);
        return oh5.f0.f319900a;
    }
}
