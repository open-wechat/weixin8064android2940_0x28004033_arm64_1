package ml2;

import ac5.m;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.sync.k;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes11.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f305773d;

    /* renamed from: e, reason: collision with root package name */
    public Object f305774e;

    /* renamed from: f, reason: collision with root package name */
    public Object f305775f;

    /* renamed from: g, reason: collision with root package name */
    public Object f305776g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f305777h;

    /* renamed from: i, reason: collision with root package name */
    public int f305778i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d f305779m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f305780n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ac5.p f305781o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f305782p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, m mVar, ac5.p pVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f305779m = dVar;
        this.f305780n = mVar;
        this.f305781o = pVar;
        this.f305782p = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f305779m, this.f305780n, this.f305781o, this.f305782p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        d dVar;
        m mVar;
        boolean z16;
        kotlinx.coroutines.sync.d dVar2;
        ac5.p pVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f305778i;
        boolean z17 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dVar = this.f305779m;
            kotlinx.coroutines.sync.d dVar3 = dVar.f305789c;
            this.f305773d = dVar3;
            this.f305774e = dVar;
            mVar = this.f305780n;
            this.f305775f = mVar;
            ac5.p pVar2 = this.f305781o;
            this.f305776g = pVar2;
            boolean z18 = this.f305782p;
            this.f305777h = z18;
            this.f305778i = 1;
            k kVar = (k) dVar3;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            z16 = z18;
            dVar2 = kVar;
            pVar = pVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z16 = this.f305777h;
            pVar = (ac5.p) this.f305776g;
            mVar = (m) this.f305775f;
            dVar = (d) this.f305774e;
            dVar2 = (kotlinx.coroutines.sync.d) this.f305773d;
            ResultKt.throwOnFailure(obj);
        }
        try {
            e eVar = dVar.f305787a;
            if (!z16) {
                z17 = false;
            }
            eVar.a(mVar, pVar, z17);
        } finally {
            try {
                ((k) dVar2).d(null);
                return f0.f319900a;
            } catch (Throwable th6) {
            }
        }
        ((k) dVar2).d(null);
        return f0.f319900a;
    }
}
