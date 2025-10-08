package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370914d;

    public d2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new d2((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370914d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.sync.d dVar = t2.f371182f;
            this.f370914d = 1;
            if (kotlinx.coroutines.sync.c.a(dVar, null, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.sync.c.b(t2.f371182f, null, 1, null);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ILinkVoIPLauncher", "initInstance: " + t2.f371181e + ", locked " + ((kotlinx.coroutines.sync.k) t2.f371182f).a(), new Object[0]);
        t2 t2Var = t2.f371180d;
        t2.f371191r = false;
        this.f370914d = 2;
        if (t2.n(t2Var, this) == aVar) {
            return aVar;
        }
        kotlinx.coroutines.sync.c.b(t2.f371182f, null, 1, null);
        return oh5.f0.f319900a;
    }
}
