package m83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f303411d;

    public d0(l0 l0Var) {
        this.f303411d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeImageView weImageView;
        WeImageView weImageView2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f303411d;
        if (!l0Var.f303483m) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout = l0Var.f303475e;
        if (multiTalkSmallControlIconLayout != null) {
            m2.j("MicroMsg.ScreenProjectReportHelper", "markClickDoodle", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 6L, 1L);
            if (multiTalkSmallControlIconLayout.isChceked) {
                b.c(l0Var.f303472b, a.f303350g, null, 2, null);
                multiTalkSmallControlIconLayout.setChecked(false);
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout2 = l0Var.f303477g;
                if (multiTalkSmallControlIconLayout2 != null) {
                    multiTalkSmallControlIconLayout2.setVisibility(0);
                }
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout3 = l0Var.f303478h;
                if (multiTalkSmallControlIconLayout3 != null) {
                    multiTalkSmallControlIconLayout3.setVisibility(0);
                }
                if (l0Var.f303480j && (weImageView = l0Var.f303482l) != null) {
                    weImageView.setVisibility(0);
                }
            } else {
                b.c(l0Var.f303472b, a.f303349f, null, 2, null);
                multiTalkSmallControlIconLayout.setChecked(true);
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout4 = l0Var.f303477g;
                if (multiTalkSmallControlIconLayout4 != null) {
                    multiTalkSmallControlIconLayout4.setVisibility(8);
                }
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout5 = l0Var.f303478h;
                if (multiTalkSmallControlIconLayout5 != null) {
                    multiTalkSmallControlIconLayout5.setVisibility(8);
                }
                if (l0Var.f303480j && (weImageView2 = l0Var.f303482l) != null) {
                    weImageView2.setVisibility(8);
                }
                MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout6 = l0Var.f303475e;
                if (multiTalkSmallControlIconLayout6 != null) {
                    multiTalkSmallControlIconLayout6.setVisibility(8);
                }
                WeImageView weImageView3 = l0Var.f303476f;
                if (weImageView3 != null) {
                    weImageView3.setVisibility(0);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI$applyClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
