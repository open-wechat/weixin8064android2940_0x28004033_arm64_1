package ht1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f264792e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, Continuation continuation) {
        super(2, continuation);
        this.f264792e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f264792e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264791d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            it1.c cVar = new it1.c(this.f264792e, "", 1);
            this.f264791d = 1;
            obj = d.a(cVar, this);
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
