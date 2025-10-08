package np0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJID f313083f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(j2 j2Var, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f313082e = j2Var;
        this.f313083f = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f313082e, this.f313083f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313081d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pq0.q qVarH4 = this.f313082e.L3().h4(this.f313083f);
            if (qVarH4 == null) {
                return null;
            }
            this.f313081d = 1;
            if (qVarH4.D(this) == aVar) {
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
