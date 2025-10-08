package q40;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.audio.t1;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import wq4.eo;

/* loaded from: classes2.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f332997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f332998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f332999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r40.l0 f333000g;

    public r0(v1 v1Var, s0 s0Var, Context context, r40.l0 l0Var) {
        this.f332997d = v1Var;
        this.f332998e = s0Var;
        this.f332999f = context;
        this.f333000g = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/location/POICorrectLogicService$showCorrectGuideView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f332997d.o();
        this.f332998e.getClass();
        Context context = this.f332999f;
        kotlin.jvm.internal.o.g(context, "context");
        r40.l0 actionInfo = this.f333000g;
        kotlin.jvm.internal.o.g(actionInfo, "actionInfo");
        if (bv4.n0.c(b5.class) == null) {
            m2.e("MicroMsg.POICorrectLogicService", "jumpTencentMapWeAppForCorrect: failed", null);
        } else {
            eo eoVar = new eo();
            eoVar.f398336e = "wx7643d5f831302ab0";
            eoVar.f398340i = "modules/ugc/pages/index/index.html";
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = eoVar.f398336e;
            w0Var.f275950a = eoVar.f398335d;
            w0Var.f275954c = 0;
            w0Var.f275956d = eoVar.f398341m;
            String page_url = eoVar.f398340i;
            kotlin.jvm.internal.o.f(page_url, "page_url");
            Uri.Builder builderBuildUpon = Uri.parse(page_url).buildUpon();
            builderBuildUpon.appendQueryParameter("src", "wxlocation");
            builderBuildUpon.appendQueryParameter("latitude", String.valueOf(actionInfo.f341892e));
            builderBuildUpon.appendQueryParameter("longitude", String.valueOf(actionInfo.f341891d));
            builderBuildUpon.appendQueryParameter(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, actionInfo.f341889b);
            builderBuildUpon.appendQueryParameter("address", actionInfo.f341890c);
            if (wk5.i0.x(actionInfo.f341888a, "qqmap_", false, 2, null)) {
                builderBuildUpon.appendQueryParameter("poi_id", wk5.i0.t(actionInfo.f341888a, "qqmap_", "", false, 4, null));
            }
            String string = builderBuildUpon.build().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            w0Var.f275960f = string;
            w0Var.f275967k = t1.CTRL_INDEX;
            ((oc) b5Var).Ia(context, w0Var);
        }
        ie0.a.h(this, "com/tencent/mm/feature/location/POICorrectLogicService$showCorrectGuideView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
