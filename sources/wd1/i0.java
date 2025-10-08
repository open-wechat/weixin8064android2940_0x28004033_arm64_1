package wd1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.t37;

/* loaded from: classes8.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f390670d;

    /* renamed from: e */
    public final /* synthetic */ t37 f390671e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f390672f;

    /* renamed from: g */
    public final /* synthetic */ c1 f390673g;

    public i0(c1 c1Var, k6 k6Var, t37 t37Var, Runnable runnable) {
        this.f390673g = c1Var;
        this.f390670d = k6Var;
        this.f390671e = t37Var;
        this.f390672f = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q91.a aVar = q91.b.f333871a;
        k6 k6Var = this.f390670d;
        String str = k6Var.a0().f72848d;
        long j16 = k6Var.a0().L;
        long j17 = k6Var.a0().M;
        t37 t37Var = this.f390671e;
        aVar.a(str, j16, j17, 2L, 2L, t37Var.f410449n);
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "openGameLiteApp, " + t37Var.f410447i, null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Nc(t37Var.f410447i, "", new h0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
