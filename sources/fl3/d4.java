package fl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewLifeDebugUI f231340d;

    public d4(RepairerNewLifeDebugUI repairerNewLifeDebugUI) {
        this.f231340d = repairerNewLifeDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = rg0.j1.u().h() + "/aff_db/newlife_mention.db";
        if (com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.vfs.w6.h(str);
        }
        u7.m(this.f231340d, "\u5df2\u7ecf\u6e05\u9664");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerNewLifeDebugUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
