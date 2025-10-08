package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f293084d;

    /* renamed from: e, reason: collision with root package name */
    public int f293085e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f293086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f293087g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f293088h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlin.jvm.internal.h0 h0Var, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f293087g = h0Var;
        this.f293088h = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x xVar = new x(this.f293087g, this.f293088h, continuation);
        xVar.f293086f = obj;
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create(new zk5.c0(((zk5.c0) obj).f445939a), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.jvm.internal.h0 h0Var;
        kotlin.jvm.internal.h0 h0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293085e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((zk5.c0) this.f293086f).f445939a;
            boolean z16 = obj2 instanceof zk5.b0;
            h0Var = this.f293087g;
            if (!z16) {
                h0Var.f292782d = obj2;
            }
            if (z16) {
                Throwable thA = zk5.c0.a(obj2);
                if (thA != null) {
                    throw thA;
                }
                Object obj3 = h0Var.f292782d;
                if (obj3 != null) {
                    if (obj3 == al5.k0.f4218a) {
                        obj3 = null;
                    }
                    this.f293086f = obj2;
                    this.f293084d = h0Var;
                    this.f293085e = 1;
                    if (this.f293088h.emit(obj3, this) == aVar) {
                        return aVar;
                    }
                    h0Var2 = h0Var;
                }
                h0Var.f292782d = al5.k0.f4220c;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h0Var2 = (kotlin.jvm.internal.h0) this.f293084d;
        ResultKt.throwOnFailure(obj);
        h0Var = h0Var2;
        h0Var.f292782d = al5.k0.f4220c;
        return oh5.f0.f319900a;
    }
}
