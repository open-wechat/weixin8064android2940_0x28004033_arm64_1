package g02;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vz1.s1;

/* loaded from: classes10.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f234679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f234680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f234679e = yVar;
        this.f234680f = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f234679e, this.f234680f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234678d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            us4.h hVarQ3 = this.f234679e.Q3();
            String field_dataId = this.f234680f.field_dataId;
            kotlin.jvm.internal.o.f(field_dataId, "field_dataId");
            this.f234678d = 1;
            if (hVarQ3.d(field_dataId, this) == aVar) {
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
