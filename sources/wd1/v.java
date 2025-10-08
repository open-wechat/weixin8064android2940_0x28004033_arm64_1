package wd1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f390760d;

    public v(c0 c0Var) {
        this.f390760d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f390760d;
        if (view == c0Var) {
            b2 b2Var = (b2) c0Var.f390597h.peekLast();
            if (b2Var == null) {
                c0Var.setVisibility(8);
            } else if (b2Var.c()) {
                b2Var.onCancel();
                c0Var.c(b2Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
