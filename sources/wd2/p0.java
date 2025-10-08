package wd2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import java.util.ArrayList;
import wq4.gu2;
import x52.nl;

/* loaded from: classes.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gu2 f391018e;

    public p0(x3 x3Var, gu2 gu2Var) {
        this.f391017d = x3Var;
        this.f391018e = gu2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$12$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f391017d;
        Activity context = x3Var.getContext();
        gu2 gu2Var = this.f391018e;
        String string = gu2Var.getString(0);
        if (string == null) {
            string = "";
        }
        String string2 = gu2Var.getString(1);
        String str = string2 != null ? string2 : "";
        x3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "#goMiniApp appId=" + string + " path=" + str, null);
        i0 i0Var = new i0(x3Var);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = string;
        w0Var.f275960f = str;
        if (((Number) ((o32.g) ((oh5.n) nl.f420558t3).getValue()).p()).intValue() == 1) {
            w0Var.f275954c = 2;
        }
        w0Var.f275967k = 1205;
        h21.e3 e3Var = h21.e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        w0Var.f275949J = true;
        w0Var.f275971o = new h0(i0Var);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$12$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
