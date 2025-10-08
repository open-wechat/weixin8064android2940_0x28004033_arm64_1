package u70;

import com.tencent.mm.ui.base.FlowLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f370585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f370587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370588h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f370589i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f370590m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(k2 k2Var, String str, di5.a aVar, FlowLayout flowLayout, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370585e = k2Var;
        this.f370586f = str;
        this.f370587g = aVar;
        this.f370588h = flowLayout;
        this.f370589i = z16;
        this.f370590m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f370585e, this.f370586f, this.f370587g, this.f370588h, this.f370589i, this.f370590m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370584d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            p1 p1Var = new p1(this.f370585e, this.f370586f, this.f370587g, this.f370588h, this.f370589i, this.f370590m, null);
            this.f370584d = 1;
            if (kotlinx.coroutines.l.g(o0Var, p1Var, this) == aVar) {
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
