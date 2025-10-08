package wd1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.t37;

/* loaded from: classes8.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f390644d;

    /* renamed from: e */
    public final /* synthetic */ t37 f390645e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f390646f;

    /* renamed from: g */
    public final /* synthetic */ c1 f390647g;

    public g0(c1 c1Var, k6 k6Var, t37 t37Var, Runnable runnable) {
        this.f390647g = c1Var;
        this.f390644d = k6Var;
        this.f390645e = t37Var;
        this.f390646f = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q91.b.f333871a.a(this.f390644d.a0().f72848d, r0.a0().L, r0.a0().M, 3L, 2L, this.f390645e.f410449n);
        this.f390647g.a();
        this.f390646f.run();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
