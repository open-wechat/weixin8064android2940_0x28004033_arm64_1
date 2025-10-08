package ls0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class bb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f299470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f299471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(vb vbVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f299470e = vbVar;
        this.f299471f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bb(this.f299470e, this.f299471f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299469d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ab abVar = new ab(this.f299470e, this.f299471f);
            this.f299469d = 1;
            obj = j.a("1042", abVar, this);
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
