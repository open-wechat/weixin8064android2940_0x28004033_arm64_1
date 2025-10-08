package r93;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343625d;

    public s(e0 e0Var) {
        this.f343625d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$initUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0 e0Var = this.f343625d;
        e0Var.M3(false, true);
        AppCompatActivity activity = e0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(MultiTaskUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        MultiTaskUIC.b4((MultiTaskUIC) c1VarA, true, true, false, false, false, false, false, false, 248, null);
        ie0.a.h(this, "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$initUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
