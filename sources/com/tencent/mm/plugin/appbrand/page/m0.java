package com.tencent.mm.plugin.appbrand.page;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.t15;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t15 f81757d;

    /* renamed from: e */
    public final /* synthetic */ o0 f81758e;

    public m0(o0 o0Var, t15 t15Var) {
        this.f81758e = o0Var;
        this.f81757d = t15Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o0 o0Var = this.f81758e;
        AppBrandMenuHeader appBrandMenuHeader = o0Var.f81837e;
        t15 t15Var = this.f81757d;
        com.tencent.mm.plugin.appbrand.k6 k6Var = o0Var.f81834b;
        String str = o0Var.f81835c;
        wt0.o0 o0Var2 = AppBrandMenuHeader.G;
        appBrandMenuHeader.getClass();
        if (t15Var.f410400o) {
            com.tencent.mm.plugin.appbrand.ui.w5 w5Var = new com.tencent.mm.plugin.appbrand.ui.w5(appBrandMenuHeader.getContext());
            w5Var.setWidth(-1);
            w5Var.setHeight(-2);
            ImageView imageView = (ImageView) w5Var.getContentView().findViewById(R.id.ocb);
            wt0.b bVar = wt0.d0.f417016a;
            bVar.b(imageView, t15Var.f410399n, null, null);
            TextView textView = (TextView) w5Var.getContentView().findViewById(R.id.r1_);
            textView.post(new com.tencent.mm.plugin.appbrand.ui.u5(textView, t15Var, w5Var));
            ((TextView) w5Var.getContentView().findViewById(R.id.r17)).setText(t15Var.f410393e);
            bVar.b((ImageView) w5Var.getContentView().findViewById(R.id.chb), t15Var.f410394f, null, new com.tencent.mm.plugin.appbrand.ui.v5(w5Var));
            ((ImageView) w5Var.getContentView().findViewById(R.id.l66)).setVisibility(t15Var.f410396h ? 0 : 8);
            ((TextView) w5Var.getContentView().findViewById(R.id.chx)).setText(t15Var.f410395g);
            w5Var.getContentView().setOnClickListener(new r0(appBrandMenuHeader, t15Var, k6Var, str));
            w5Var.getContentView().measure(0, 0);
            w5Var.showAsDropDown(appBrandMenuHeader, 0, -(appBrandMenuHeader.getHeight() + w5Var.getContentView().getMeasuredHeight() + appBrandMenuHeader.getContext().getResources().getDimensionPixelSize(R.dimen.aii)));
            com.tencent.mm.plugin.appbrand.report.s0.f(k6Var.f70470m, k6Var.g2().e1(), str, 3, appBrandMenuHeader.f81295f ? 2 : 1);
        }
    }
}
