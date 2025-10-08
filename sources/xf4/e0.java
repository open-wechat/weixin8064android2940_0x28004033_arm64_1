package xf4;

import android.view.View;
import android.widget.Button;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423045d;

    public e0(s0 s0Var) {
        this.f423045d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f423045d;
        Button button = s0Var.f423171w;
        if (button == null) {
            kotlin.jvm.internal.o.o("threeMonthsBtn");
            throw null;
        }
        if (button.isSelected()) {
            Button button2 = s0Var.f423171w;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("threeMonthsBtn");
                throw null;
            }
            button2.setSelected(false);
            s0Var.P = 0;
            s0Var.Q = 0;
            s0Var.f423172x = 0;
        } else {
            Button button3 = s0Var.f423169u;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("oneWeekBtn");
                throw null;
            }
            button3.setSelected(false);
            Button button4 = s0Var.f423170v;
            if (button4 == null) {
                kotlin.jvm.internal.o.o("oneMonthBtn");
                throw null;
            }
            button4.setSelected(false);
            Button button5 = s0Var.f423171w;
            if (button5 == null) {
                kotlin.jvm.internal.o.o("threeMonthsBtn");
                throw null;
            }
            button5.setSelected(true);
            s0.c(s0Var, z.f423201f);
        }
        s0.b(s0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
