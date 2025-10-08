package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(String str, Continuation continuation) {
        super(2, continuation);
        this.f353972e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f353972e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353971d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f353971d = 1;
            if (kotlinx.coroutines.j1.b(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strFa = ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa();
        String str = this.f353972e;
        if (!kotlin.jvm.internal.o.b(strFa, str)) {
            s1.f353982d.l().g0(str);
        }
        return oh5.f0.f319900a;
    }
}
