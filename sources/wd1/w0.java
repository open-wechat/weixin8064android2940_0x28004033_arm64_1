package wd1;

import android.content.Context;
import android.view.View;
import android.widget.RatingBar;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.bg6;
import wq4.lh0;

/* loaded from: classes4.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f390767d;

    /* renamed from: e */
    public final /* synthetic */ c1 f390768e;

    public w0(c1 c1Var, Context context) {
        this.f390768e = c1Var;
        this.f390767d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f390768e;
        RatingBar ratingBar = c1Var.f390620k;
        if (ratingBar != null) {
            int rating = (int) ratingBar.getRating();
            c1Var.getClass();
            bg6 bg6Var = new bg6();
            bg6Var.f395552d = c1Var.f390610a;
            bg6Var.f395553e = 3;
            lh0 lh0Var = new lh0();
            bg6Var.f395554f = lh0Var;
            lh0Var.f404059d = rating;
            c1Var.f390612c = rating;
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "saveEvaluateScore, userName:%s, score:%d", c1Var.f390610a, Integer.valueOf(rating));
            c1Var.j(bg6Var);
            Context context = this.f390767d;
            co.a.makeText(context, context.getString(R.string.lh), 0).show();
            c1Var.f390611b = true;
            c1Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
