package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewLifeDebugUI f231325d;

    public b4(RepairerNewLifeDebugUI repairerNewLifeDebugUI) {
        this.f231325d = repairerNewLifeDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u7.m(this.f231325d, "\u5df2\u8bbe\u7f6e");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
