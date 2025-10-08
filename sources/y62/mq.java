package y62;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class mq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431280d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(er erVar) {
        super(0);
        this.f431280d = erVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        er erVar = this.f431280d;
        ViewGroup viewGroup = erVar.f430556J;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.t3 t3Var = yc2.t3.f434552g;
            p0Var.zf(t3Var);
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderLiveExitAnimateOpUIC) zVar.a((AppCompatActivity) activity).a(FinderLiveExitAnimateOpUIC.class)).f110553q = true;
            com.tencent.mm.plugin.finder.live.view.kc kcVar = erVar.f208501e;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            if (k0Var != null) {
                aj0.c.e(k0Var, aj0.b.f3788o, null, 2, null);
            }
            p62.p8.f325054a.a(3, ((zd2.v0) erVar.business(zd2.v0.class)).K4, ((zd2.v0) erVar.business(zd2.v0.class)).W1, true);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var2 = (yc2.p0) mVarC;
            xd2.n nVar = qb2.nc.D;
            yc2.p0.Qe(p0Var2, activity, t3Var, nVar != null ? nVar.f422715k : null, false, null, 24, null);
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld().x0();
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().R0();
        }
        return oh5.f0.f319900a;
    }
}
