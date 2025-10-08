package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ls0.a0 f375338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, ls0.a0 a0Var, Continuation continuation) {
        super(3, continuation);
        this.f375337d = maasFakeVideoPlayUIC;
        this.f375338e = a0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v vVar = new v(this.f375337d, this.f375338e, (Continuation) obj3);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375337d;
        m2.j(maasFakeVideoPlayUIC.f65712d, "performCreation onCompletion", null);
        this.f375338e.f299417a.setOnPlaybackMediaTimeDidChange(maasFakeVideoPlayUIC.f65723r);
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC2 = this.f375337d;
        MaasFakeVideoPlayUIC.D3(maasFakeVideoPlayUIC2, null, null, false, maasFakeVideoPlayUIC2.f65726u, 7, null);
        return oh5.f0.f319900a;
    }
}
