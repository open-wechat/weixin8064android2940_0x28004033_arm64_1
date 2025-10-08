package qw4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f340712d;

    public d0(i0 i0Var) {
        this.f340712d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/appbrand/AppBrandServiceImageBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f340712d;
        h0 h0Var = i0Var.f340748r;
        if (h0Var != null) {
            h0Var.a();
        }
        i0Var.f340740g.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/appbrand/AppBrandServiceImageBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
