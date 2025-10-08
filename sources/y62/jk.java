package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f431022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nk f431023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(long j16, nk nkVar, Continuation continuation) {
        super(2, continuation);
        this.f431022e = j16;
        this.f431023f = nkVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jk(this.f431022e, this.f431023f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431021d;
        long j16 = this.f431022e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f431021d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        nk nkVar = this.f431023f;
        com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "dismiss after delay " + j16, null);
        nkVar.a4("delayDismissJob", false);
        return oh5.f0.f319900a;
    }
}
