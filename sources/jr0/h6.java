package jr0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em0.h f282622f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f282623g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(z7 z7Var, em0.h hVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f282621e = z7Var;
        this.f282622f = hVar;
        this.f282623g = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h6(this.f282621e, this.f282622f, this.f282623g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282620d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282620d = 1;
            if (z7.e(this.f282621e, this.f282622f, this.f282623g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
