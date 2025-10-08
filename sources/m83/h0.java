package m83;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f303437d;

    public h0(l0 l0Var) {
        this.f303437d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f303437d;
        if (!l0Var.f303483m) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout = l0Var.f303478h;
        if (multiTalkSmallControlIconLayout != null) {
            m2.j("MicroMsg.ScreenProjectReportHelper", "markClickSpeakerOn", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 8L, 1L);
            r83.g.f343355a.b(6, 1);
            if (multiTalkSmallControlIconLayout.isEnabled()) {
                if (multiTalkSmallControlIconLayout.isChceked) {
                    Context context = l0Var.f303471a;
                    l0Var.b(context, context.getResources().getString(R.string.ibu));
                    MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout2 = l0Var.f303478h;
                    if (multiTalkSmallControlIconLayout2 != null) {
                        multiTalkSmallControlIconLayout2.setContentDescription(a3.j(R.string.h28));
                    }
                    multiTalkSmallControlIconLayout.setChecked(false);
                } else {
                    Context context2 = l0Var.f303471a;
                    l0Var.b(context2, context2.getResources().getString(R.string.ibv));
                    MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout3 = l0Var.f303478h;
                    if (multiTalkSmallControlIconLayout3 != null) {
                        multiTalkSmallControlIconLayout3.setContentDescription(a3.j(R.string.h29));
                    }
                    multiTalkSmallControlIconLayout.setChecked(true);
                }
                ((rd5.t0) rd5.t0.f344539d).g(new g0(multiTalkSmallControlIconLayout));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
