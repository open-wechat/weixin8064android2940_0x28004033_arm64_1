package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418979d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f418981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f418982g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(i2 i2Var, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f418981f = i2Var;
        this.f418982g = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u2 u2Var = new u2(this.f418981f, this.f418982g, continuation);
        u2Var.f418980e = obj;
        return u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u2) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [l2.q0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ?? r86;
        t2 t2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418979d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r86 = (l2.a0) this.f418980e;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l2.a0 a0Var = (l2.a0) this.f418980e;
            ResultKt.throwOnFailure(obj);
            r86 = a0Var;
        }
        do {
            t2Var = new t2(this.f418981f, this.f418982g, null);
            this.f418980e = r86;
            this.f418979d = 1;
            r86 = (l2.q0) r86;
        } while (r86.v(t2Var, this) != aVar);
        return aVar;
    }
}
