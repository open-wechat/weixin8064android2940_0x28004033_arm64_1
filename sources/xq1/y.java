package xq1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426955d;

    /* renamed from: e, reason: collision with root package name */
    public long f426956e;

    /* renamed from: f, reason: collision with root package name */
    public int f426957f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f426958g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f426959h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f426958g = b0Var;
        this.f426959h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f426958g, this.f426959h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlinx.coroutines.sync.m] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.sync.o oVar;
        long j16;
        kotlinx.coroutines.sync.m mVar;
        Throwable th6;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426957f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.sync.m mVar2 = (kotlinx.coroutines.sync.m) ((oh5.n) this.f426958g.f426893j).getValue();
                this.f426955d = mVar2;
                long j17 = this.f426959h;
                this.f426956e = j17;
                this.f426957f = 1;
                oVar = (kotlinx.coroutines.sync.o) mVar2;
                if (oVar.a(this) == aVar) {
                    return aVar;
                }
                j16 = j17;
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mVar = (kotlinx.coroutines.sync.m) this.f426955d;
                    try {
                        ResultKt.throwOnFailure(obj);
                        ((kotlinx.coroutines.sync.o) mVar).b();
                        return f0.f319900a;
                    } catch (Throwable th7) {
                        th6 = th7;
                        ((kotlinx.coroutines.sync.o) mVar).b();
                        throw th6;
                    }
                }
                j16 = this.f426956e;
                ?? r16 = (kotlinx.coroutines.sync.m) this.f426955d;
                ResultKt.throwOnFailure(obj);
                oVar = r16;
            }
            this.f426955d = oVar;
            this.f426957f = 2;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
            mVar = oVar;
            ((kotlinx.coroutines.sync.o) mVar).b();
            return f0.f319900a;
        } catch (Throwable th8) {
            mVar = oVar;
            th6 = th8;
            ((kotlinx.coroutines.sync.o) mVar).b();
            throw th6;
        }
    }
}
