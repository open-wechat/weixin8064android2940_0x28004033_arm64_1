package ng3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTabLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabLayout f311172d;

    /* renamed from: e */
    public final /* synthetic */ int f311173e;

    public q(BizProfileTabLayout bizProfileTabLayout, int i16) {
        this.f311172d = bizProfileTabLayout;
        this.f311173e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileTabLayout bizProfileTabLayout = this.f311172d;
        di5.l onTabSelected = bizProfileTabLayout.getOnTabSelected();
        if (onTabSelected != null) {
            onTabSelected.invoke(Integer.valueOf(this.f311173e));
        }
        di5.a onVideoTabSelected = bizProfileTabLayout.getOnVideoTabSelected();
        if (onVideoTabSelected != null) {
            onVideoTabSelected.invoke();
        }
        bizProfileTabLayout.G();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
