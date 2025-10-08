package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes13.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x3 f89801d;

    public u3(x3 x3Var) {
        this.f89801d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.kzh || view.getId() == R.id.kzd) {
            x3 x3Var = this.f89801d;
            d5 d5Var = x3Var.f90061f;
            if (d5Var != null && d5Var.isShowing()) {
                x3Var.f90061f.dismiss();
            }
            if (!x3Var.f90072q.W()) {
                float f16 = x3Var.f90070o;
                WindowManager.LayoutParams attributes = x3Var.f90056a.getWindow().getAttributes();
                attributes.screenBrightness = f16;
                x3Var.f90056a.getWindow().setAttributes(attributes);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
