package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231449d;

    public o4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231449d = repairerPatchDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((rd5.t0) rd5.t0.f344539d).h(new n4(this.f231449d), "Updater");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
