package y62;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f430337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m82.h hVar, Continuation continuation, g gVar) {
        super(2, continuation);
        this.f430336d = hVar;
        this.f430337e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f430336d, continuation, this.f430337e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("CreateNextNoticeGuide", "showBubble: getLivePrepare error: " + ((m82.a) ((m82.b) this.f430336d).f303333b), null);
        tw4.u7.makeText(this.f430337e.B3(), R.string.msg_net_error, 0).show();
        return oh5.f0.f319900a;
    }
}
