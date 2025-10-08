package y62;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.he0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.mg1;

/* loaded from: classes.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431298d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431299e;

    /* renamed from: f, reason: collision with root package name */
    public Object f431300f;

    /* renamed from: g, reason: collision with root package name */
    public int f431301g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mg1 f431302h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kd2.g0 f431303i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f431304m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(mg1 mg1Var, kd2.g0 g0Var, t1 t1Var, Continuation continuation) {
        super(2, continuation);
        this.f431302h = mg1Var;
        this.f431303i = g0Var;
        this.f431304m = t1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f431302h, this.f431303i, this.f431304m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        kd2.g0 g0Var;
        mg1 mg1Var;
        t1 t1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431301g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mg1 mg1Var2 = this.f431302h;
            if (mg1Var2 != null && (g0Var = this.f431303i) != null) {
                StringBuilder sb6 = new StringBuilder("gotoLive liveMode: ");
                hu1 hu1Var = (hu1) mg1Var2.getCustom(0);
                sb6.append(hu1Var != null ? new Integer(hu1Var.getInteger(0)) : null);
                sb6.append(" liveSubMode: ");
                hu1 hu1Var2 = (hu1) mg1Var2.getCustom(0);
                sb6.append(hu1Var2 != null ? new Integer(hu1Var2.getInteger(1)) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", sb6.toString(), null);
                t1 t1Var2 = this.f431304m;
                this.f431298d = t1Var2;
                this.f431299e = g0Var;
                this.f431300f = mg1Var2;
                this.f431301g = 1;
                Object objG = g0Var.g(null, this);
                if (objG == aVar) {
                    return aVar;
                }
                mg1Var = mg1Var2;
                obj = objG;
                t1Var = t1Var2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mg1Var = (mg1) this.f431300f;
        g0Var = (kd2.g0) this.f431299e;
        t1Var = (t1) this.f431298d;
        ResultKt.throwOnFailure(obj);
        kd2.p pVar = (kd2.p) obj;
        if (pVar instanceof kd2.m) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "startLiveCheck failed, errCode:" + ((kd2.m) pVar).f288480a, null);
        } else if (pVar instanceof kd2.o) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "startLiveCheck continueLive", null);
            g0Var.b(((kd2.o) pVar).f288482a);
        } else {
            if (!(pVar instanceof kd2.n)) {
                throw new oh5.j();
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderCreateLiveGuideController", "startLiveCheck success", null);
            he0 he0Var = (he0) t1Var.E3(he0.class);
            if (he0Var != null) {
                he0Var.s1(false);
            }
            Intent intent = new Intent();
            intent.putExtra("KEY_PARAMS_POST_CREATE_LIVE", mg1Var.toByteArray());
            intent.putExtra("KEY_PARAMS_POST_STRATEGY_ID", t1Var.f431748t);
            intent.putExtra("KEY_PARAMS_POST_GUIDE_LIVE_ID", t1Var.f431749u);
            intent.putExtra("KEY_PARAMS_POST_GUIDE_FINDER_USER_NAME", t1Var.f431750v);
            g0Var.c(intent, ((kd2.n) pVar).f288481a, false);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            yc2.n3 n3Var = yc2.n3.f434168p;
            h4Var.getClass();
            h4Var.f433944c0 = n3Var;
            h4Var.m(n3Var);
            h4Var.a("strategy_id", String.valueOf(t1Var.f431748t));
            h4Var.a("guide_live_id", String.valueOf(t1Var.f431749u));
            h4Var.a("guide_finderusername", t1Var.f431750v);
        }
        return oh5.f0.f319900a;
    }
}
