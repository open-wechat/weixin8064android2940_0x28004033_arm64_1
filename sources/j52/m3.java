package j52;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f277102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277103f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f277104g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f277105h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f277106i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f277107m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f277108n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f277109o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ xd2.b f277110p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f277111q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(s3 s3Var, String str, Context context, long j16, long j17, boolean z16, boolean z17, boolean z18, xd2.b bVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f277102e = s3Var;
        this.f277103f = str;
        this.f277104g = context;
        this.f277105h = j16;
        this.f277106i = j17;
        this.f277107m = z16;
        this.f277108n = z17;
        this.f277109o = z18;
        this.f277110p = bVar;
        this.f277111q = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f277102e, this.f277103f, this.f277104g, this.f277105h, this.f277106i, this.f277107m, this.f277108n, this.f277109o, this.f277110p, this.f277111q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277101d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            l3 l3Var = new l3(this.f277102e, this.f277103f, this.f277104g, this.f277105h, this.f277106i, this.f277107m, this.f277108n, this.f277109o, this.f277110p, this.f277111q, null);
            this.f277101d = 1;
            if (kotlinx.coroutines.l.g(o0Var, l3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
