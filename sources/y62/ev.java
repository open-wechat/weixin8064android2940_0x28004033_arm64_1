package y62;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mu1;

/* loaded from: classes.dex */
public final class ev extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iv f430579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qp2.f f430580f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430581g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f430582h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ mu1 f430583i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(m82.h hVar, Continuation continuation, iv ivVar, qp2.f fVar, kotlin.jvm.internal.h0 h0Var, Context context, mu1 mu1Var) {
        super(2, continuation);
        this.f430578d = hVar;
        this.f430579e = ivVar;
        this.f430580f = fVar;
        this.f430581g = h0Var;
        this.f430582h = context;
        this.f430583i = mu1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ev(this.f430578d, continuation, this.f430579e, this.f430580f, this.f430581g, this.f430582h, this.f430583i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ev evVar = (ev) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        evVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f430579e.f430932m, "showAlertDialog cgi succ", null);
        this.f430580f.b();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = (com.tencent.mm.ui.widget.dialog.g0) this.f430581g.f292782d;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        Context context = this.f430582h;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        mu1 mu1Var = this.f430583i;
        String str = mu1Var.f405166g;
        if (str == null || str.length() == 0) {
            String str2 = mu1Var.f405167h;
            r1Var.g(str2 != null ? str2 : "");
        } else {
            r1Var.t(mu1Var.f405166g);
            String str3 = mu1Var.f405167h;
            r1Var.g(str3 != null ? str3 : "");
        }
        r1Var.n(context.getResources().getString(R.string.d3z));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
