package wd1;

import android.content.Context;
import android.view.View;
import android.widget.RatingBar;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f390761d;

    /* renamed from: e */
    public final /* synthetic */ String f390762e;

    /* renamed from: f */
    public final /* synthetic */ String f390763f;

    /* renamed from: g */
    public final /* synthetic */ c1 f390764g;

    public v0(c1 c1Var, Context context, String str, String str2) {
        this.f390764g = c1Var;
        this.f390761d = context;
        this.f390762e = str;
        this.f390763f = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f390764g;
        c1Var.c(4, 1);
        RatingBar ratingBar = c1Var.f390620k;
        int rating = ratingBar != null ? (int) ratingBar.getRating() : 0;
        c1Var.getClass();
        if (bv4.n0.c(b5.class) != null) {
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = "wxbfac0b7aca45dd68";
            w0Var.f275950a = "gh_af145dc05189@app";
            w0Var.f275954c = 0;
            w0Var.f275967k = 1147;
            w0Var.f275960f = String.format("/pages/edit/edit.html?appid=%s&appName=%s&score=%s", this.f390762e, this.f390763f, Integer.valueOf(rating));
            w0Var.f275971o = new j0(c1Var);
            ((oc) b5Var).Ia(this.f390761d, w0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
