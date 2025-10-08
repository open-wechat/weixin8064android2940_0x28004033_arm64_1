package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPullDownWidgetDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPullDownWidgetDemoUI f231341d;

    public d5(RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI) {
        this.f231341d = repairerPullDownWidgetDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPullDownWidgetDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f231341d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPullDownWidgetDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
