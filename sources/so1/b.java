package so1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f357672d;

    /* renamed from: e */
    public Object f357673e;

    /* renamed from: f */
    public int f357674f;

    /* renamed from: g */
    public final /* synthetic */ k f357675g;

    /* renamed from: h */
    public final /* synthetic */ o f357676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f357675g = kVar;
        this.f357676h = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f357675g, this.f357676h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        zo1.a aVar;
        n nVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f357674f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = this.f357675g;
            zo1.a aVar3 = kVar.f357714e;
            o oVar = this.f357676h;
            n nVar2 = (n) oVar;
            yo1.j jVar = kVar.f357712c;
            String str = ((n) oVar).f357717a;
            this.f357672d = aVar3;
            this.f357673e = nVar2;
            this.f357674f = 1;
            obj = jVar.c(str, this);
            if (obj == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
            nVar = nVar2;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = (n) this.f357673e;
            aVar = (zo1.a) this.f357672d;
            ResultKt.throwOnFailure(obj);
        }
        yo1.e yuvTextureGroupWrapper = (yo1.e) obj;
        kotlin.jvm.internal.o.g(nVar, "<this>");
        kotlin.jvm.internal.o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        zo1.b bVar = new zo1.b(nVar.f357720c, nVar.f357718b, yuvTextureGroupWrapper);
        this.f357672d = null;
        this.f357673e = null;
        this.f357674f = 2;
        obj = aVar.c(bVar, this);
        return obj == aVar2 ? aVar2 : obj;
    }
}
