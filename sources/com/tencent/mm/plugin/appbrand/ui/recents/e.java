package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.p6;
import com.tencent.mm.plugin.appbrand.appusage.q6;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandLauncherDesktopReporter;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.gh0;

/* loaded from: classes8.dex */
public final class e extends m implements q6 {

    /* renamed from: q, reason: collision with root package name */
    public final r4 f84838q;

    public e(FragmentActivity fragmentActivity, ViewGroup viewGroup) {
        super(fragmentActivity, viewGroup);
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        kotlin.jvm.internal.o.d(r4VarA);
        this.f84838q = r4VarA;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.q6
    public p6 a() {
        return p6.f72138f;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, com.tencent.mm.plugin.appbrand.appusage.q6
    public void b(gh0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        r4 r4Var = this.f84838q;
        if (!r4Var.getBoolean("kv_want_show_entry", false) && info.f399900e == 1) {
            r4Var.putBoolean("kv_want_show_entry", true);
        }
        n(info);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, com.tencent.mm.plugin.appbrand.ui.recents.c
    public void e() {
        l(true);
        l(kotlin.jvm.internal.o.b(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_appbrand_desktop_live_entrance_enable, "", true), "1") && this.f84838q.getBoolean("kv_want_show_entry", false));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void j(WeImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        imageView.setVisibility(0);
        imageView.setImageResource(R.raw.icons_outline_miniprogram_live);
        imageView.setIconColor(this.f84888e.getResources().getColor(R.color.f35369a8));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m
    public String m() {
        return this.f84888e.getString(R.string.f46238q1);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = "gh_bc64bb356935@app";
        w0Var.f275954c = 0;
        w0Var.f275956d = 0;
        w0Var.f275967k = 1001;
        w0Var.f275968l = "";
        oc ocVar = (oc) ((b5) bv4.n0.c(b5.class));
        FragmentActivity fragmentActivity = this.f84888e;
        ocVar.Ia(fragmentActivity, w0Var);
        if (this.f84896p != null) {
            com.tencent.mm.plugin.appbrand.report.k0 k0Var = com.tencent.mm.plugin.appbrand.report.k0.f82815d;
            kotlin.jvm.internal.o.f(fragmentActivity, "getActivity(...)");
            AppBrandLauncherDesktopReporter appBrandLauncherDesktopReporterA = k0Var.a(fragmentActivity);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19468, 3, Integer.valueOf(this.f84896p.f399901f), "", "", "", "", Long.valueOf(appBrandLauncherDesktopReporterA.f82696d));
        }
    }
}
