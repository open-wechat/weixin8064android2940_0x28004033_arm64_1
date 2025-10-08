package ba2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f13855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f13856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(m82.h hVar, Continuation continuation, w0 w0Var) {
        super(2, continuation);
        this.f13855d = hVar;
        this.f13856e = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f13855d, continuation, this.f13856e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLivePkGiftSelectPanelWidget", "requestGiftPanelList fail: " + ((m82.a) ((m82.b) this.f13855d).f303333b), null);
        w0.w(this.f13856e);
        return oh5.f0.f319900a;
    }
}
