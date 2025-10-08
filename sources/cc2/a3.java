package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.xa;
import wq4.fz1;

/* loaded from: classes.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22056d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22057e;

    /* renamed from: f, reason: collision with root package name */
    public Object f22058f;

    /* renamed from: g, reason: collision with root package name */
    public int f22059g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p8 f22060h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h3 f22061i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ fz1 f22062m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22063n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(p8 p8Var, h3 h3Var, fz1 fz1Var, com.tencent.mm.plugin.finder.view.w2 w2Var, Continuation continuation) {
        super(2, continuation);
        this.f22060h = p8Var;
        this.f22061i = h3Var;
        this.f22062m = fz1Var;
        this.f22063n = w2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(this.f22060h, this.f22061i, this.f22062m, this.f22063n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        qp2.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22059g;
        fz1 config = this.f22062m;
        h3 h3Var = this.f22061i;
        p8 p8Var = this.f22060h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMActivity context = p8Var.f22521d;
            String string = context.getResources().getString(R.string.f9y);
            y2 y2Var = y2.f22795d;
            kotlin.jvm.internal.o.g(context, "context");
            qp2.f fVar2 = new qp2.f();
            fVar2.f338743c = 500L;
            new WeakReference(context);
            qp2.q qVar = new qp2.q();
            if (string != null) {
                qVar.f338764c = string;
            }
            qVar.f338765d = y2Var;
            qVar.f338767a = new WeakReference(context);
            fVar2.f338742b = qVar;
            fVar2.a();
            this.f22056d = fVar2;
            this.f22057e = h3Var;
            this.f22058f = config;
            this.f22059g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            h3Var.f22290i = new z2(new us4.n(rVar));
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            xa xaVar = h3Var.f22290i;
            kotlin.jvm.internal.o.g(config, "config");
            k32.i.f286015e.s(config, xaVar);
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
            fVar = fVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (qp2.f) this.f22056d;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        fVar.b();
        h3Var.f22290i = null;
        if (zBooleanValue) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_RECOMMEND_CONFIG_STRING_SYNC, com.tencent.mm.sdk.platformtools.x8.l(config.toByteArray()));
            this.f22063n.h();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AnchorRecommendOption", "modifyLiveUserRecommendSetting: cgi fail", null);
            MMActivity mMActivity = p8Var.f22521d;
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(mMActivity);
            b4Var.f198353c = mMActivity.getResources().getString(R.string.luw);
            b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
