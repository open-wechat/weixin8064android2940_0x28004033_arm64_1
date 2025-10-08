package k83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollapseView f287478d;

    public k(CollapseView collapseView) {
        this.f287478d = collapseView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CollapseView collapseView = this.f287478d;
        if (collapseView.f141517y) {
            if (com.tencent.mm.plugin.multitalk.model.e3.sa().m().j()) {
                com.tencent.mm.plugin.multitalk.model.u0.f141343i++;
            }
            collapseView.f141517y = false;
            collapseView.g();
            collapseView.f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
