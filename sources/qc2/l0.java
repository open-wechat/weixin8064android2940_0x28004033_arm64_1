package qc2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveLevelProgressView;
import com.tencent.mm.sdk.platformtools.m2;
import j52.v1;
import java.util.ArrayList;
import md2.k4;
import qb2.nc;
import wq4.jp1;
import wq4.xo1;
import x52.nl;
import zd2.i2;
import zd2.k2;
import zd2.x0;

/* loaded from: classes.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLevelProgressView f335495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xo1 f335496f;

    public l0(kotlin.jvm.internal.h0 h0Var, FinderLiveLevelProgressView finderLiveLevelProgressView, xo1 xo1Var) {
        this.f335494d = h0Var;
        this.f335495e = finderLiveLevelProgressView;
        this.f335496f = xo1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        LiveMutableData liveMutableData;
        jp1 jp1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveLevelProgressView$update$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xo1 xo1Var = (xo1) this.f335494d.f292782d;
        v1.N = xo1Var != null ? xo1Var.getInteger(0) : 0;
        nc ncVar = nc.f334681a;
        x0 x0Var = (x0) ncVar.i(x0.class);
        v1.P = x0Var != null ? x0Var.f444314n : null;
        x0 x0Var2 = (x0) ncVar.i(x0.class);
        long j16 = 0;
        v1.Q = x0Var2 != null ? x0Var2.f444313m : 0L;
        x0 x0Var3 = (x0) ncVar.i(x0.class);
        if (x0Var3 != null && (jp1Var = x0Var3.f444317q) != null) {
            j16 = jp1Var.getLong(0);
        }
        v1.R = j16;
        tb2.e eVar = nc.E;
        v1.S = eVar != null ? k4.f304092a.e0(eVar) : 2;
        x0 x0Var4 = (x0) ncVar.i(x0.class);
        if (x0Var4 == null || (str = x0Var4.f444321u) == null) {
            str = "";
        }
        v1.T = str;
        FinderLiveLevelProgressView finderLiveLevelProgressView = this.f335495e;
        m2.j(finderLiveLevelProgressView.f108736d, "FinderLiveGiftPkgUIC.currentLevel = " + v1.N, null);
        nl nlVar = nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) nl.S4).getValue()).p()).booleanValue()) {
            Activity activity = (Activity) com.tencent.mm.app.x.INSTANCE.i().get();
            if (activity != null) {
                ((v4) ((s00.x0) n0.c(s00.x0.class))).cb(activity, null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveLevelProgressView$update$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str2 = finderLiveLevelProgressView.f108736d;
        StringBuilder sb6 = new StringBuilder("url: ");
        xo1 xo1Var2 = this.f335496f;
        sb6.append(xo1Var2.getString(3));
        m2.j(str2, sb6.toString(), null);
        String strW0 = k4.f304092a.w0(xo1Var2);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strW0);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.n(finderLiveLevelProgressView.getContext(), "webview", ".ui.tools.WebViewUI", intent, 1016);
        k2 k2Var = (k2) ncVar.i(k2.class);
        if (k2Var != null && (liveMutableData = k2Var.f443866f) != null) {
            liveMutableData.postValue(new i2(false, 0, 2, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveLevelProgressView$update$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
