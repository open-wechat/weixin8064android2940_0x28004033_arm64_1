package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f352638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f352639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(long j16, RefreshLoadMoreLayout refreshLoadMoreLayout, Continuation continuation) {
        super(2, continuation);
        this.f352639e = j16;
        this.f352640f = refreshLoadMoreLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t4(this.f352639e, this.f352640f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352638d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f352638d = 1;
            if (kotlinx.coroutines.j1.b(this.f352639e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "requestOptLayout recoverVerticalScroll", null);
        this.f352640f.setForbidVerticalScroll(false);
        return oh5.f0.f319900a;
    }
}
