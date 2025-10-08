package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartNearbyFromLauncherRecentsListEvent;
import com.tencent.mm.plugin.appbrand.appusage.o2;
import com.tencent.mm.plugin.appbrand.appusage.p6;
import com.tencent.mm.plugin.appbrand.appusage.q6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class l1 extends m implements q6 {

    /* renamed from: q, reason: collision with root package name */
    public boolean f84887q;

    public l1(FragmentActivity fragmentActivity, ViewGroup viewGroup) {
        super(fragmentActivity, viewGroup);
        this.f84887q = p();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.q6
    public p6 a() {
        return p6.f72137e;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, com.tencent.mm.plugin.appbrand.ui.recents.c
    public void e() {
        boolean z16 = true;
        l(true);
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).Ob() != 1) {
            z16 = false;
        }
        l(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, com.tencent.mm.plugin.appbrand.ui.recents.c
    public void h() {
        super.h();
        if (this.f84887q || !p()) {
            return;
        }
        this.f84887q = true;
        e();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void j(WeImageView weImageView) {
        weImageView.setVisibility(0);
        weImageView.setImageResource(R.raw.icons_outlined_location);
        weImageView.setIconColor(this.f84888e.getResources().getColor(R.color.f35336g));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m
    public String m() {
        return this.f84888e.getResources().getString(R.string.f46180nx);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListNearByHeader", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FragmentActivity fragmentActivity = this.f84888e;
        if (fragmentActivity == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListNearByHeader", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (this.f84887q) {
            q(fragmentActivity);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListNearByHeader", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        r();
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).vb(fragmentActivity, "nearby", "android.permission.ACCESS_FINE_LOCATION", yt4.g0.f439611v.f439617e, new k1(this, fragmentActivity));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListNearByHeader", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final boolean p() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.d(this.f84888e, "android.permission.ACCESS_FINE_LOCATION", true)) {
            if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439611v)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Context context) {
        new StartNearbyFromLauncherRecentsListEvent().e();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1001;
        ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).b(context, "gh_2b2e3862a1fb@app", null, "pages/index/index.html", 0, 0, appBrandStatObject, null, null);
        r();
        com.tencent.mm.plugin.appbrand.report.model.j0 j0Var = new com.tencent.mm.plugin.appbrand.report.model.j0();
        j0Var.f82908a = com.tencent.mm.plugin.appbrand.report.model.i0.TOP_ENTRANCE_IN_DESKTOP;
        j0Var.f82909b = 0;
        j0Var.f82910c = "";
        j0Var.f82912e = com.tencent.mm.plugin.appbrand.report.model.h0.NEARBY_MINI_PROGRAM;
        j0Var.a();
    }

    public final void r() {
        FragmentActivity fragmentActivity = this.f84888e;
        if (fragmentActivity == null) {
            return;
        }
        o2 o2Var = ((AppBrandLauncherUI) fragmentActivity).f84140i;
        if (o2Var != null) {
            o2Var.f72127a[8] = "1";
        }
        if (this.f84896p != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19468, 2, "", "", "", "", "", Long.valueOf(com.tencent.mm.plugin.appbrand.report.k0.f82815d.a(fragmentActivity).f82696d));
        }
    }
}
