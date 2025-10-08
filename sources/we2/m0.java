package we2;

import android.content.Context;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.w6;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import s65.q1;
import wq4.al2;
import wq4.km2;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f391363d;

    /* renamed from: e, reason: collision with root package name */
    public int f391364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f391366g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f391367h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f391368i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f391369m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ q1 f391370n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(BaseFinderFeed baseFinderFeed, MegaVideoFlowLoader megaVideoFlowLoader, al2 al2Var, boolean z16, Context context, q1 q1Var, Continuation continuation) {
        super(2, continuation);
        this.f391365f = baseFinderFeed;
        this.f391366g = megaVideoFlowLoader;
        this.f391367h = al2Var;
        this.f391368i = z16;
        this.f391369m = context;
        this.f391370n = q1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f391365f, this.f391366g, this.f391367h, this.f391368i, this.f391369m, this.f391370n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((km2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        kotlin.jvm.internal.h0 h0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391364e;
        MegaVideoFlowLoader megaVideoFlowLoader = this.f391366g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            to2.w0 w0Var = (to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class);
            BaseFinderFeed baseFinderFeed = this.f391365f;
            w0Var.B3(baseFinderFeed.getItemId());
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0 g0VarC = megaVideoFlowLoader.c();
            g0VarC.getClass();
            List listD = g0VarC.d();
            kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
            ah0.v.H(listD, new com.tencent.mm.plugin.finder.megavideo.topstory.flow.d0(baseFinderFeed));
            g0VarC.e(4);
            kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
            List listD2 = megaVideoFlowLoader.c().d();
            kotlin.jvm.internal.o.f(listD2, "<get-seeLaterDetailList>(...)");
            cf2.c cVar = (cf2.c) ph5.n0.X(listD2);
            h0Var3.f292782d = cVar;
            if (cVar != null) {
                h0Var = h0Var3;
                ah0.v.V(new l0(this.f391368i, this.f391369m, this.f391366g, this.f391370n, h0Var, this.f391365f));
                return oh5.f0.f319900a;
            }
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0 g0VarC2 = megaVideoFlowLoader.c();
            this.f391363d = h0Var3;
            this.f391364e = 1;
            if (g0VarC2.f(this.f391367h, 50L, this) == aVar) {
                return aVar;
            }
            h0Var2 = h0Var3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var2 = (kotlin.jvm.internal.h0) this.f391363d;
            ResultKt.throwOnFailure(obj);
        }
        List listD3 = megaVideoFlowLoader.c().d();
        kotlin.jvm.internal.o.f(listD3, "<get-seeLaterDetailList>(...)");
        h0Var2.f292782d = (cf2.c) ph5.n0.X(listD3);
        h0Var = h0Var2;
        ah0.v.V(new l0(this.f391368i, this.f391369m, this.f391366g, this.f391370n, h0Var, this.f391365f));
        return oh5.f0.f319900a;
    }
}
