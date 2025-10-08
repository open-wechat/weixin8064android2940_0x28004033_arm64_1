package f03;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f224836d;

    public i0(k0 k0Var) {
        this.f224836d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f224836d;
        k0Var.v();
        k0Var.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
