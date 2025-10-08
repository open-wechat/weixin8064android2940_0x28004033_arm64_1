package u70;

import com.tencent.mm.ui.base.FlowLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f370694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370695f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f370696g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370697h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f370698i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370699m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(di5.a aVar, k2 k2Var, String str, FlowLayout flowLayout, kotlin.jvm.internal.c0 c0Var, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f370694e = aVar;
        this.f370695f = k2Var;
        this.f370696g = str;
        this.f370697h = flowLayout;
        this.f370698i = c0Var;
        this.f370699m = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f370694e, this.f370695f, this.f370696g, this.f370697h, this.f370698i, this.f370699m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370693d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            w1 w1Var = new w1(this.f370694e, this.f370695f, this.f370696g, this.f370697h, this.f370698i, this.f370699m, null);
            this.f370693d = 1;
            if (kotlinx.coroutines.l.g(o0Var, w1Var, this) == aVar) {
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
