package ww;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f417678d;

    /* renamed from: e, reason: collision with root package name */
    public Object f417679e;

    /* renamed from: f, reason: collision with root package name */
    public Object f417680f;

    /* renamed from: g, reason: collision with root package name */
    public int f417681g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f417682h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ bn4.b f417683i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f417684m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, bn4.b bVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f417682h = str;
        this.f417683i = bVar;
        this.f417684m = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f417682h, this.f417683i, this.f417684m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f417681g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f417682h;
            this.f417678d = str;
            bn4.b bVar = this.f417683i;
            this.f417679e = bVar;
            String str2 = this.f417684m;
            this.f417680f = str2;
            this.f417681g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rg0.j1.d().g(new mp4.e(str, bVar, str2, new e(rVar)));
            obj = rVar.i();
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
