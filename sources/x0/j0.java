package x0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j0 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f418788e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f418789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l2.s f418790g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f418791h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f418792i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.p f418793m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l2.s sVar, di5.a aVar, di5.a aVar2, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418790g = sVar;
        this.f418791h = aVar;
        this.f418792i = aVar2;
        this.f418793m = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j0 j0Var = new j0(this.f418790g, this.f418791h, this.f418792i, this.f418793m, continuation);
        j0Var.f418789f = obj;
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l2.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418788e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar2 = (l2.c) this.f418789f;
            long j16 = this.f418790g.f295237a;
            i0 i0Var = new i0(this.f418793m);
            this.f418789f = cVar2;
            this.f418788e = 1;
            Object objF = p0.f(cVar2, j16, i0Var, this);
            if (objF == aVar) {
                return aVar;
            }
            cVar = cVar2;
            obj = objF;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (l2.c) this.f418789f;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            List list = ((l2.o0) cVar).f295222i.f295226h.f295200a;
            int size = list.size();
            for (int i17 = 0; i17 < size; i17++) {
                l2.s sVar = (l2.s) list.get(i17);
                kotlin.jvm.internal.o.g(sVar, "<this>");
                if ((sVar.b() || !sVar.f295243g || sVar.f295240d) ? false : true) {
                    sVar.a();
                }
            }
            this.f418791h.invoke();
        } else {
            this.f418792i.invoke();
        }
        return oh5.f0.f319900a;
    }
}
