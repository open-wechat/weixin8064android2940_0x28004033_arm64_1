package d1;

import di5.q;
import j1.d5;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import oh5.f0;
import vh5.l;
import w0.c0;
import x0.f2;
import y0.o;

/* loaded from: classes12.dex */
public final class d extends l implements q {

    /* renamed from: d, reason: collision with root package name */
    public int f207393d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f207394e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ long f207395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f207396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f207397h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2 f207398i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f207399m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16, o oVar, u2 u2Var, d5 d5Var, Continuation continuation) {
        super(3, continuation);
        this.f207396g = z16;
        this.f207397h = oVar;
        this.f207398i = u2Var;
        this.f207399m = d5Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long j16 = ((z1.e) obj2).f441011a;
        d dVar = new d(this.f207396g, this.f207397h, this.f207398i, this.f207399m, (Continuation) obj3);
        dVar.f207394e = (f2) obj;
        dVar.f207395f = j16;
        return dVar.invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207393d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f2 f2Var = (f2) this.f207394e;
            long j16 = this.f207395f;
            if (this.f207396g) {
                o oVar = this.f207397h;
                u2 u2Var = this.f207398i;
                d5 d5Var = this.f207399m;
                this.f207393d = 1;
                Object objF = y0.f(new c0(f2Var, j16, oVar, u2Var, d5Var, null), this);
                if (objF != aVar) {
                    objF = f0Var;
                }
                if (objF == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
