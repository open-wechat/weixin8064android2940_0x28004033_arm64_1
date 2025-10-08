package os0;

import gf5.as;
import gf5.db;
import gf5.eb;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321790d;

    public a(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321790d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f321790d = 1;
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new db();
            lVar.f66575b = new eb();
            lVar.f66577d = 20785;
            lVar.f66576c = "/cgi-bin/micromsg-bin/findergettranscribeparam";
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            iVar.k(lVar.a());
            objB = ch0.h.b(iVar, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objB;
        if (!fVar.b()) {
            return new ho0.x(null, 0, 0, 0, 15, null);
        }
        int i17 = ((eb) fVar.f66523d).f239602d;
        as asVar = i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? null : as.M4a : as.Aac : as.Silk : as.Wav : as.Pcm;
        kotlin.jvm.internal.o.f(asVar, "forNumber(...)");
        int iOrdinal = asVar.ordinal();
        fo0.a aVar2 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? fo0.a.f232255e : fo0.a.f232257g : fo0.a.f232256f : fo0.a.f232255e;
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        return new ho0.x(aVar2, 0, ((eb) fVar2).f239603e, ((eb) fVar2).f239604f, 2, null);
    }
}
