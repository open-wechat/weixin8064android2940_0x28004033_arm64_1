package m83;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f303417d;

    public f0(l0 l0Var) {
        this.f303417d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f303417d;
        if (!l0Var.f303483m) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout = l0Var.f303477g;
        if (multiTalkSmallControlIconLayout != null) {
            m2.j("MicroMsg.ScreenProjectReportHelper", "markClickMute", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 7L, 1L);
            r83.g.f343355a.b(5, 1);
            if (multiTalkSmallControlIconLayout.isChceked) {
                Context context = l0Var.f303471a;
                l0Var.b(context, context.getResources().getString(R.string.ibc));
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout2 = l0Var.f303477g;
                if (multiTalkSmallControlIconLayout2 != null) {
                    multiTalkSmallControlIconLayout2.setContentDescription(a3.j(R.string.h25));
                }
                multiTalkSmallControlIconLayout.setChecked(false);
            } else {
                Context context2 = l0Var.f303471a;
                l0Var.b(context2, context2.getResources().getString(R.string.ibd));
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout3 = l0Var.f303477g;
                if (multiTalkSmallControlIconLayout3 != null) {
                    multiTalkSmallControlIconLayout3.setContentDescription(a3.j(R.string.h24));
                }
                multiTalkSmallControlIconLayout.setChecked(true);
            }
            ((rd5.t0) rd5.t0.f344539d).g(new e0(multiTalkSmallControlIconLayout));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
