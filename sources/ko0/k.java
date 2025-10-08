package ko0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f291777d;

    /* renamed from: e */
    public final /* synthetic */ m f291778e;

    /* renamed from: f */
    public final /* synthetic */ c f291779f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f291778e = mVar;
        this.f291779f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f291778e, this.f291779f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f291777d;
        c cVar = this.f291779f;
        m mVar = this.f291778e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = mVar.f291786a;
            this.f291777d = 1;
            obj = fVar.a(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        e eVar = (e) obj;
        if (eVar.f291764c) {
            throw new CancellationException("submitTask false");
        }
        AtomicInteger atomicInteger = (AtomicInteger) mVar.f291789d.get(cVar.f291757a);
        int iIncrementAndGet = atomicInteger != null ? atomicInteger.incrementAndGet() : 0;
        Integer num = (Integer) mVar.f291790e.get(cVar.f291757a);
        if (num != null && iIncrementAndGet == num.intValue()) {
            kotlinx.coroutines.l.d(mVar.f291794i, null, null, new h(mVar, cVar.f291757a, eVar, null), 3, null);
        }
        mVar.f291787b.decrementAndGet();
        this.f291777d = 2;
        if (m.a(mVar, "executor submit", this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
