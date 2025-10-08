package k3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f285882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f285883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f285884f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f285885g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, o oVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f285883e = z16;
        this.f285884f = oVar;
        this.f285885g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f285883e, this.f285884f, this.f285885g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f285882d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f285883e;
            o oVar = this.f285884f;
            if (z16) {
                k2.e eVar = oVar.f285893d;
                long j16 = this.f285885g;
                int i17 = i3.w.f266521c;
                long j17 = i3.w.f266520b;
                this.f285882d = 2;
                if (eVar.a(j16, j17, this) == aVar) {
                    return aVar;
                }
            } else {
                k2.e eVar2 = oVar.f285893d;
                int i18 = i3.w.f266521c;
                long j18 = i3.w.f266520b;
                long j19 = this.f285885g;
                this.f285882d = 1;
                if (eVar2.a(j18, j19, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
