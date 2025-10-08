package wd1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import java.util.ArrayList;
import wq4.r37;

/* loaded from: classes7.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f390636d;

    /* renamed from: e */
    public final /* synthetic */ r37 f390637e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f390638f;

    /* renamed from: g */
    public final /* synthetic */ c1 f390639g;

    public f0(c1 c1Var, k6 k6Var, r37 r37Var, Runnable runnable) {
        this.f390639g = c1Var;
        this.f390636d = k6Var;
        this.f390637e = r37Var;
        this.f390638f = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f390639g;
        c1Var.i(this.f390636d, true, null, this.f390637e);
        c1Var.a();
        this.f390638f.run();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandEvaluateDialogHelper$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
