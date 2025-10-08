package w0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f387853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f387854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f387855f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f387856g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f387857h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(boolean z16, m3 m3Var, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f387854e = z16;
        this.f387855f = m3Var;
        this.f387856g = f16;
        this.f387857h = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c3(this.f387854e, this.f387855f, this.f387856g, this.f387857h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387853d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f387854e) {
                m3 m3Var = this.f387855f;
                float f16 = this.f387856g;
                this.f387853d = 1;
                if (x0.o2.b(m3Var, f16, null, this, 2, null) == aVar) {
                    return aVar;
                }
            } else {
                m3 m3Var2 = this.f387855f;
                float f17 = this.f387857h;
                this.f387853d = 2;
                if (x0.o2.b(m3Var2, f17, null, this, 2, null) == aVar) {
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
