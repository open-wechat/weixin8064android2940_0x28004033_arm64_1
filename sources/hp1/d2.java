package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d2 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263892d;

    public d2(CollectMainUI collectMainUI) {
        this.f263892d = collectMainUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectMainUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        CollectMainUI collectMainUI = this.f263892d;
        collectMainUI.i7(collectMainUI.B1);
        if (collectMainUI.B1 != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20032, "wxface2face", "LongClick", "", "", "", "", 3, Integer.valueOf(collectMainUI.B1.f412213d), 0, collectMainUI.X6(), Integer.valueOf(collectMainUI.Z6()), collectMainUI.Y6());
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/collect/ui/CollectMainUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
