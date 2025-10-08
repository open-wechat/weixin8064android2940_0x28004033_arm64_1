package ac2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public int f2385d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f2386e;

    /* renamed from: f */
    public final /* synthetic */ long f2387f;

    /* renamed from: g */
    public final /* synthetic */ long f2388g;

    /* renamed from: h */
    public final /* synthetic */ long f2389h;

    /* renamed from: i */
    public final /* synthetic */ float f2390i;

    /* renamed from: m */
    public final /* synthetic */ String f2391m;

    /* renamed from: n */
    public final /* synthetic */ JSONArray f2392n;

    /* renamed from: o */
    public final /* synthetic */ String f2393o;

    /* renamed from: p */
    public final /* synthetic */ int f2394p;

    /* renamed from: q */
    public final /* synthetic */ int f2395q;

    /* renamed from: r */
    public final /* synthetic */ int f2396r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.a aVar, long j16, long j17, long j18, float f16, String str, JSONArray jSONArray, String str2, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f2386e = aVar;
        this.f2387f = j16;
        this.f2388g = j17;
        this.f2389h = j18;
        this.f2390i = f16;
        this.f2391m = str;
        this.f2392n = jSONArray;
        this.f2393o = str2;
        this.f2394p = i16;
        this.f2395q = i17;
        this.f2396r = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f2386e, this.f2387f, this.f2388g, this.f2389h, this.f2390i, this.f2391m, this.f2392n, this.f2393o, this.f2394p, this.f2395q, this.f2396r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2385d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            sd5.a aVar2 = sd5.a.f354954f;
            g gVar = new g(this.f2387f, this.f2388g, this.f2389h, this.f2390i, this.f2391m, this.f2392n, this.f2393o, this.f2394p, this.f2395q, this.f2396r, null);
            this.f2385d = 1;
            if (kotlinx.coroutines.l.g(aVar2, gVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.a aVar3 = this.f2386e;
        if (aVar3 != null) {
            aVar3.invoke();
        }
        return f0.f319900a;
    }
}
