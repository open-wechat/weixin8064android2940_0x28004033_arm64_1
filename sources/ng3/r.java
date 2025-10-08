package ng3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTabLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabLayout f311174d;

    /* renamed from: e */
    public final /* synthetic */ int f311175e;

    public r(BizProfileTabLayout bizProfileTabLayout, int i16) {
        this.f311174d = bizProfileTabLayout;
        this.f311175e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileTabLayout bizProfileTabLayout = this.f311174d;
        di5.l onTabSelected = bizProfileTabLayout.getOnTabSelected();
        if (onTabSelected != null) {
            onTabSelected.invoke(Integer.valueOf(this.f311175e));
        }
        di5.a onAudioTabSelected = bizProfileTabLayout.getOnAudioTabSelected();
        if (onAudioTabSelected != null) {
            onAudioTabSelected.invoke();
        }
        bizProfileTabLayout.E();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/BizProfileTabLayout$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
