package fl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMMXWebDebugUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMMXWebDebugUI f231507d;

    public w2(RepairerMMXWebDebugUI repairerMMXWebDebugUI) {
        this.f231507d = repairerMMXWebDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerMMXWebDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mc0.e eVar = (mc0.e) bv4.n0.c(mc0.e.class);
        AppCompatActivity context = this.f231507d.getContext();
        ((nc0.a0) eVar).getClass();
        com.tencent.mm.xwebutil.t0.a(context, 5);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerMMXWebDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
