package we2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f391389f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391390g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f391391h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ al2 f391392i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.p f391393m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.p f391394n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context, long j16, String str, boolean z16, al2 al2Var, di5.p pVar, di5.p pVar2, Continuation continuation) {
        super(2, continuation);
        this.f391388e = context;
        this.f391389f = j16;
        this.f391390g = str;
        this.f391391h = z16;
        this.f391392i = al2Var;
        this.f391393m = pVar;
        this.f391394n = pVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f391388e, this.f391389f, this.f391390g, this.f391391h, this.f391392i, this.f391393m, this.f391394n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391387d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u0 u0Var = u0.f391426a;
            Context context = this.f391388e;
            long j16 = this.f391389f;
            String str = this.f391390g;
            boolean z16 = this.f391391h;
            al2 al2Var = this.f391392i;
            di5.p pVar = this.f391393m;
            di5.p pVar2 = this.f391394n;
            this.f391387d = 1;
            if (u0Var.o(context, j16, str, z16, al2Var, pVar, pVar2, this) == aVar) {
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
