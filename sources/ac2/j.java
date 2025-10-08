package ac2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f2407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f2408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f2410g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f2411h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2412i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2413m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2414n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ JSONArray f2415o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j16, String str, long j17, long j18, int i16, int i17, int i18, JSONArray jSONArray, Continuation continuation) {
        super(2, continuation);
        this.f2408e = j16;
        this.f2409f = str;
        this.f2410g = j17;
        this.f2411h = j18;
        this.f2412i = i16;
        this.f2413m = i17;
        this.f2414n = i18;
        this.f2415o = jSONArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f2408e, this.f2409f, this.f2410g, this.f2411h, this.f2412i, this.f2413m, this.f2414n, this.f2415o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2407d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            sd5.a aVar2 = sd5.a.f354954f;
            i iVar = new i(this.f2408e, this.f2409f, this.f2410g, this.f2411h, this.f2412i, this.f2413m, this.f2414n, this.f2415o, null);
            this.f2407d = 1;
            if (kotlinx.coroutines.l.g(aVar2, iVar, this) == aVar) {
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
