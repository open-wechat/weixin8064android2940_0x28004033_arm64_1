package ng3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTabLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabLayout f311170d;

    public o(BizProfileTabLayout bizProfileTabLayout) {
        this.f311170d = bizProfileTabLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onServiceTabSelected = this.f311170d.getOnServiceTabSelected();
        if (onServiceTabSelected != null) {
            onServiceTabSelected.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
