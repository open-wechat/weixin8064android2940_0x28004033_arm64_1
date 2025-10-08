package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334203d;

    public bb(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bb(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new bb((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334203d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f334203d = 1;
            if (kotlinx.coroutines.j1.b(90000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "GetLiveMsg_TimeOut", null);
        ah0.z.a(np2.b.f313277b, "GetLiveMsg_TimeOut", false, null, null, false, false, null, 124, null);
        return oh5.f0.f319900a;
    }
}
