package k83;

import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;

/* loaded from: classes13.dex */
public class x4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a5 f287679d;

    public x4(a5 a5Var) {
        this.f287679d = a5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f287679d;
        MultiTalkMainUI multiTalkMainUI = a5Var.f287289d;
        if (multiTalkMainUI == null || multiTalkMainUI.isFinishing()) {
            return;
        }
        if (a5Var.f287289d.findViewById(R.id.k6o) != null) {
            a5Var.f287289d.findViewById(R.id.k6o).setOnClickListener(null);
        }
        CollapseView collapseView = a5Var.H;
        if (collapseView != null) {
            collapseView.setLinkToAutoMobileListener(null);
        }
        a5Var.getClass();
        a5Var.f287297o.setVisibility(8);
        a5Var.f287298p.setVisibility(8);
    }
}
