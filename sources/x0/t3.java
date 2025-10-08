package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418972d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f418974f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l2.a0 f418975g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.q f418976h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f418977i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(h2 h2Var, l2.a0 a0Var, di5.q qVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f418974f = h2Var;
        this.f418975g = a0Var;
        this.f418976h = qVar;
        this.f418977i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t3 t3Var = new t3(this.f418974f, this.f418975g, this.f418976h, this.f418977i, continuation);
        t3Var.f418973e = obj;
        return t3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418972d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f418973e;
            h2 h2Var = this.f418974f;
            ((kotlinx.coroutines.sync.k) h2Var.f418767g).c(null);
            h2Var.f418765e = false;
            h2Var.f418766f = false;
            s3 s3Var = new s3(this.f418976h, x0Var, this.f418974f, this.f418977i, null);
            this.f418972d = 1;
            if (((l2.q0) this.f418975g).v(s3Var, this) == aVar) {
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
