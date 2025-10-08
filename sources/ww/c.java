package ww;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f417651d;

    /* renamed from: e, reason: collision with root package name */
    public Object f417652e;

    /* renamed from: f, reason: collision with root package name */
    public Object f417653f;

    /* renamed from: g, reason: collision with root package name */
    public Object f417654g;

    /* renamed from: h, reason: collision with root package name */
    public Object f417655h;

    /* renamed from: i, reason: collision with root package name */
    public Object f417656i;

    /* renamed from: m, reason: collision with root package name */
    public int f417657m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f417658n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f417659o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f417660p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f417661q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f417662r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f417663s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.tencent.mm.pluginsdk.model.app.d dVar, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        super(2, continuation);
        this.f417658n = dVar;
        this.f417659o = str;
        this.f417660p = str2;
        this.f417661q = str3;
        this.f417662r = str4;
        this.f417663s = str5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f417658n, this.f417659o, this.f417660p, this.f417661q, this.f417662r, this.f417663s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f417657m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.pluginsdk.model.app.d dVar = this.f417658n;
            String str = this.f417659o;
            String str2 = this.f417660p;
            String str3 = this.f417661q;
            String str4 = this.f417662r;
            String str5 = this.f417663s;
            this.f417651d = dVar;
            this.f417652e = str;
            this.f417653f = str2;
            this.f417654g = str3;
            this.f417655h = str4;
            this.f417656i = str5;
            this.f417657m = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rg0.j1.d().g(new oh3.i0(dVar, str, str2, str3, str4, str5, false, new b(rVar)));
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
