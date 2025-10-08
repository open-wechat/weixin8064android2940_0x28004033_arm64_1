package ht1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f264764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Long l16, Continuation continuation) {
        super(2, continuation);
        this.f264764e = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f264764e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264763d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Long l16 = this.f264764e;
            if (l16 == null || (string = l16.toString()) == null) {
                string = "";
            }
            it1.b bVar = new it1.b(string);
            this.f264763d = 1;
            obj = d.a(bVar, this);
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
