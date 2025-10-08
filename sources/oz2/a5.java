package oz2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f323269d;

    public a5(i5 i5Var) {
        this.f323269d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/LabelDetailDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f323269d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/LabelDetailDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
