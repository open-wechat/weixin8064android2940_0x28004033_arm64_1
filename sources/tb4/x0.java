package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f363349d;

    public x0(c1 c1Var) {
        this.f363349d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MagicTimeEditPlugin$checkInit$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f363349d;
        r0 r0Var = c1Var.f363056s;
        if (r0Var != null) {
            ((i1) r0Var).a();
        }
        c1Var.f363044d.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MagicTimeEditPlugin$checkInit$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
