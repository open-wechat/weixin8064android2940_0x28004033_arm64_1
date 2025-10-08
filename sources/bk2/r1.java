package bk2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f16774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f16775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f16775e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f16775e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f16774d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f16774d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("FinderLiveReplayerPlugin", "detachBlock timeout", null);
        this.f16775e.invoke();
        return oh5.f0.f319900a;
    }
}
