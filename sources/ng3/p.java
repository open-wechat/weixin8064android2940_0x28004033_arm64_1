package ng3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTabLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabLayout f311171d;

    public p(BizProfileTabLayout bizProfileTabLayout) {
        this.f311171d = bizProfileTabLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileTabLayout bizProfileTabLayout = this.f311171d;
        di5.a onMsgTabSelected = bizProfileTabLayout.getOnMsgTabSelected();
        if (onMsgTabSelected != null) {
            onMsgTabSelected.invoke();
        }
        di5.l onTabSelected = bizProfileTabLayout.getOnTabSelected();
        if (onTabSelected != null) {
            onTabSelected.invoke(0);
        }
        bizProfileTabLayout.F();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
