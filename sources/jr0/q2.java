package jr0;

import com.tencent.mm.udr.api.CheckParameterModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282844d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282845e;

    /* renamed from: f, reason: collision with root package name */
    public int f282846f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f282847g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f282848h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f282847g = str;
        this.f282848h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f282847g, this.f282848h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282846f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f282847g;
            this.f282844d = str;
            String str2 = this.f282848h;
            this.f282845e = str2;
            this.f282846f = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(new CheckParameterModel(str, ph5.c0.d(str2), 0, null), new p2(nVar));
            obj = nVar.a();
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
