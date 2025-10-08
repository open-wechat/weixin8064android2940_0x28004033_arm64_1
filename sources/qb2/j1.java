package qb2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.c81;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f334496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m82.h hVar, Continuation continuation, e4 e4Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f334495d = hVar;
        this.f334496e = e4Var;
        this.f334497f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f334495d, continuation, this.f334496e, this.f334497f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        tr1 tr1Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c81 c81Var = (c81) ((m82.i) this.f334495d).f303345b;
        boolean zY = ah0.v.y(c81Var.getInteger(1), 1);
        e4 e4Var = this.f334496e;
        if (zY) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dot);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            e4Var.getClass();
            ah0.v.V(new e3(e4Var, string, R.raw.icons_outlined_done));
            StringBuilder sb6 = new StringBuilder("doLikeLive attended lottery success,lotteryId:");
            xd2.x xVar = ((qe2.z2) e4Var.l(qe2.z2.class)).f336339m;
            sb6.append((xVar == null || (tr1Var = xVar.f422778d) == null) ? null : tr1Var.getString(0));
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, sb6.toString(), null);
            if (!md2.k4.f304092a.A1()) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Md((yc2.p0) mVarC, yc2.c4.f433784i, "", null, 0, null, 28, null);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_popup_joined_toast", null, fe2.l5.f228148u1.a(), 25561);
            }
        }
        if (ah0.v.y(c81Var.getInteger(1), 8)) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nmj);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            e4Var.getClass();
            ah0.v.V(new e3(e4Var, string2, R.raw.icons_outlined_done));
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "doLikeLive MMFinderLiveStatusFlag_AttendedLiveGiftActivity success", null);
        }
        if (ah0.v.y(c81Var.getInteger(1), 4)) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.u7.makeText(context, context.getResources().getString(R.string.dzd), 0).show();
        }
        this.f334497f.f292782d = c81Var;
        return oh5.f0.f319900a;
    }
}
