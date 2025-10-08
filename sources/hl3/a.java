package hl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.RepairerRefreshLayoutDemoUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerRefreshLayoutDemoUI f263202d;

    public a(RepairerRefreshLayoutDemoUI repairerRefreshLayoutDemoUI) {
        this.f263202d = repairerRefreshLayoutDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/refresh/RepairerRefreshLayoutDemoUI$onCreate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerRefreshLayoutDemoUI.L6(this.f263202d, 9);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/refresh/RepairerRefreshLayoutDemoUI$onCreate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
