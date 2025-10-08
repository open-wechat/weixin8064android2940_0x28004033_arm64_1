package se2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import h21.a2;
import java.util.ArrayList;
import qb2.d4;
import qb2.ge;
import wq4.la0;
import x52.nl;

/* loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f355023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ la0 f355024e;

    public g1(l1 l1Var, la0 la0Var) {
        this.f355023d = l1Var;
        this.f355024e = la0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setProductInfoIfNeeded$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        la0 la0Var = this.f355024e;
        String str = "";
        if (la0Var == null || (string = la0Var.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        if (la0Var != null && (string2 = la0Var.getString(1)) != null) {
            str = string2;
        }
        w0Var.f275960f = str;
        w0Var.f275967k = 1205;
        float f16 = nk.b(a3.f181960a).y;
        if (a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(a3.f181960a).x;
        }
        w0Var.G = new HalfScreenConfig(true, (int) ((nl.f420402a.n() / 100.0f) * f16), null, false, null, false, null, a2.f258102f, true, false, null, null, true, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, true, 0, false, true, false, false, null, null, null, false, null, null, false, -1073746308, 2045, null);
        ge geVar = new ge();
        geVar.f334406n = false;
        geVar.f334411s = true;
        w0Var.f275965i = geVar;
        d4 d4Var = d4.f334257a;
        Context context = this.f355023d.f355048b.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d4Var.o(context, this.f355023d.f355047a.S0(), w0Var, this.f355023d.f355047a.X0());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget$setProductInfoIfNeeded$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
