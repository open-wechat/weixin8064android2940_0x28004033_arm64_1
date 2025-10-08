package i73;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f268032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f268033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f268034f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f268033e = cVar;
        this.f268034f = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f268033e, this.f268034f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268032d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f268033e.f268040g;
            if (h2Var != null) {
                this.f268032d = 1;
                if (h2Var.emit(this.f268034f, this) == aVar) {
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
