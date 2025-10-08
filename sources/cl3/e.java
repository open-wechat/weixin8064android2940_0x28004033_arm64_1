package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.BaseRepairerPrefUI;
import com.tencent.mm.plugin.repairer.ui.RepairerMainUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRepairerPrefUI f24799d;

    public e(BaseRepairerPrefUI baseRepairerPrefUI) {
        this.f24799d = baseRepairerPrefUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/BaseRepairerPrefUI$onCreate$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        RepairerMainUI repairerMainUI = this.f24799d;
        if (repairerMainUI instanceof RepairerMainUI) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(repairerMainUI.getContext());
            r1Var.t("");
            r1Var.g("\u662f\u5426\u91cd\u7f6e\u6240\u6709\u7ef4\u4fee\u5382\u914d\u7f6e");
            r1Var.a(true);
            r1Var.b(new d(repairerMainUI));
            r1Var.o();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/repairer/ui/BaseRepairerPrefUI$onCreate$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
