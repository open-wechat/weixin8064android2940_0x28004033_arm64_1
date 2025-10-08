package ki3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class b3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f289968d;

    public b3(d3 d3Var) {
        this.f289968d = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordBeautifyPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d3 d3Var = this.f289968d;
        if (d3Var.f290006h) {
            boolean z16 = !d3Var.f290007i;
            d3Var.f290007i = z16;
            d3Var.a(z16);
        } else {
            boolean z17 = !d3Var.f290008m;
            d3Var.f290008m = z17;
            d3Var.a(z17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordBeautifyPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
