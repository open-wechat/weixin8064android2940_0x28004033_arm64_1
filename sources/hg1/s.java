package hg1;

import java.util.LinkedList;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f261419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Consumer f261421g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(LinkedList linkedList, String str, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f261419e = linkedList;
        this.f261420f = str;
        this.f261421g = consumer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f261419e, this.f261420f, this.f261421g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261418d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = z.f261454a;
            this.f261418d = 1;
            obj = zVar.d(this.f261419e, this.f261420f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        r rVar = new r(this.f261421g, (j) obj, null);
        this.f261418d = 2;
        if (kotlinx.coroutines.l.g(f3Var, rVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
