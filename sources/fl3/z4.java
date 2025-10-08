package fl3;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPullDownWidgetDemoUI;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPullDownWidgetDemoUI f231540d;

    public z4(RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI) {
        this.f231540d = repairerPullDownWidgetDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPullDownWidgetDemoUI$bindViewAndFakeData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerPullDownWidgetDemoUI repairerPullDownWidgetDemoUI = this.f231540d;
        u7.i(repairerPullDownWidgetDemoUI.getContext(), "\u5df2\u8bbe\u7f6e", 0);
        FrameLayout frameLayout = repairerPullDownWidgetDemoUI.e;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("layoutContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPullDownWidgetDemoUI$bindViewAndFakeData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
