package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f324872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f324873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f324872e = j16;
        this.f324873f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f324872e, this.f324873f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324871d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324871d = 1;
            if (kotlinx.coroutines.j1.b(this.f324872e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#updateBubbleInfo iconTickerJpb time to hide.", null);
        b bVar = this.f324873f.f324905n;
        if (bVar != null) {
            ((o) bVar).a();
        }
        return oh5.f0.f319900a;
    }
}
