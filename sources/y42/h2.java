package y42;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f429552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o60.v f429553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f429554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f429555g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(o60.v vVar, boolean z16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f429553e = vVar;
        this.f429554f = z16;
        this.f429555g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f429553e, this.f429554f, this.f429555g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f429552d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f429553e;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            g2 g2Var = new g2(this.f429554f, this.f429555g);
            this.f429552d = 1;
            if (m82.g.b((com.tencent.mm.modelbase.n1) obj2, g2Var, this) == aVar) {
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
