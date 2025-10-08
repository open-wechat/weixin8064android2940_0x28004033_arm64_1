package hl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.RepairerRefreshLayoutDemoUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerRefreshLayoutDemoUI f263207d;

    public f(RepairerRefreshLayoutDemoUI repairerRefreshLayoutDemoUI) {
        this.f263207d = repairerRefreshLayoutDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/refresh/RepairerRefreshLayoutDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerRefreshLayoutDemoUI.L6(this.f263207d, 4);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/refresh/RepairerRefreshLayoutDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
