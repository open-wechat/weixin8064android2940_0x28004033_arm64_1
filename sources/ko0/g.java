package ko0;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f291765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f291766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f291767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f291766e = dVar;
        this.f291767f = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f291766e, this.f291767f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f291765d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = this.f291766e;
            if (!dVar.f291761b.isEmpty()) {
                m mVar = this.f291767f;
                mVar.f291789d.put(dVar.f291760a, new AtomicInteger(0));
                mVar.f291790e.put(dVar.f291760a, new Integer(dVar.f291761b.size()));
                mVar.f291791f.put(dVar.f291760a, dVar);
                this.f291765d = 1;
                if (m.a(mVar, "start submit", this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
