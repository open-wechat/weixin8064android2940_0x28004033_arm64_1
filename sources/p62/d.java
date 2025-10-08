package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f324684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f324685f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f324686g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, z52.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f324684e = lVar;
        this.f324685f = hVar;
        this.f324686g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f324684e, this.f324685f, this.f324686g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324683d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324683d = 1;
            if (kotlinx.coroutines.j1.b(1250L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z52.h hVar = this.f324685f;
        String str = hVar != null ? hVar.field_rewardProductId : null;
        l lVar = this.f324684e;
        String str2 = this.f324686g;
        l.c(lVar, str, 1, str2);
        l.e(lVar, hVar != null ? hVar.field_rewardProductId : null, str2, 1);
        return oh5.f0.f319900a;
    }
}
