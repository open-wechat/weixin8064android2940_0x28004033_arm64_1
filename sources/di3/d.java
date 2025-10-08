package di3;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f211725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f211726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i16, Continuation continuation) {
        super(2, continuation);
        this.f211726e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f211726e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f211725d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j jVar = j.f211739a;
            this.f211725d = 1;
            obj = jVar.d(this.f211726e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
