package np0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313226d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f313227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f313228f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313228f = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f313228f, continuation);
        vVar.f313227e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313226d;
        j2 j2Var = this.f313228f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f313227e;
            ArrayList arrayList = new ArrayList();
            j2Var.n4(new u(x0Var, arrayList));
            this.f313226d = 1;
            if (kotlinx.coroutines.h.a(arrayList, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j2Var.A4();
        return oh5.f0.f319900a;
    }
}
