package s85;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f353870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f353871e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z16, p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353870d = z16;
        this.f353871e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f353870d, this.f353871e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0 p0Var = this.f353871e;
        boolean z16 = this.f353870d;
        if (!z16) {
            x85.h.b(p0Var.f353954n, false, 1, null);
            if (p0Var.C0() || z16) {
                bv4.m mVarC = bv4.n0.c(s95.o.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                s95.o.Rc((s95.o) mVarC, context, false, 2, null);
                com.tencent.mm.plugin.voipmp.platform.f0.f167272b.d(z16, true, b0.f353856a);
            }
            return f0Var;
        }
        x85.h hVar = p0Var.f353954n;
        hVar.getClass();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
        r1Var.t(is4.a.r(a3.f181960a, R.string.k_t));
        r1Var.j(is4.a.r(a3.f181960a, R.string.f46319sg));
        r1Var.i(x85.e.f421542a);
        r1Var.m(R.string.k_s);
        r1Var.k(is4.a.d(a3.f181960a, R.color.f36137vo));
        r1Var.l(new x85.g(hVar));
        hVar.f421546b = r1Var.q();
        return f0Var;
    }
}
