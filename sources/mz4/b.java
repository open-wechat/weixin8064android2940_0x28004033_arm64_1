package mz4;

import d30.o0;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f307853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f307854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f307855f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f307856g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar, o0 o0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f307854e = jVar;
        this.f307855f = o0Var;
        this.f307856g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f307854e, this.f307855f, this.f307856g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f307853d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = new a(this.f307855f, this.f307856g);
            this.f307853d = 1;
            if (this.f307854e.a(aVar2, this) == aVar) {
                return aVar;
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
