package m83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f303408d;

    public c0(l0 l0Var) {
        this.f303408d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeImageView weImageView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f303408d;
        if (!l0Var.f303483m) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout = l0Var.f303475e;
        if (multiTalkSmallControlIconLayout != null) {
            multiTalkSmallControlIconLayout.setChecked(false);
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout2 = l0Var.f303475e;
        if (multiTalkSmallControlIconLayout2 != null) {
            multiTalkSmallControlIconLayout2.setVisibility(0);
        }
        b.c(l0Var.f303472b, a.f303350g, null, 2, null);
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout3 = l0Var.f303477g;
        if (multiTalkSmallControlIconLayout3 != null) {
            multiTalkSmallControlIconLayout3.setVisibility(0);
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout4 = l0Var.f303478h;
        if (multiTalkSmallControlIconLayout4 != null) {
            multiTalkSmallControlIconLayout4.setVisibility(0);
        }
        if (l0Var.f303480j && (weImageView = l0Var.f303482l) != null) {
            weImageView.setVisibility(0);
        }
        WeImageView weImageView2 = l0Var.f303476f;
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
