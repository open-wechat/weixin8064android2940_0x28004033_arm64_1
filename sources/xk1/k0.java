package xk1;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewToolUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ TmplWebViewToolUI f424387d;

    public k0(TmplWebViewToolUI tmplWebViewToolUI) {
        this.f424387d = tmplWebViewToolUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        String str;
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/timeline/preload/ui/TmplWebViewToolUI$onResetAfterCreate$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = TmplWebViewToolUI.f89075w3;
        TmplWebViewToolUI tmplWebViewToolUI = this.f424387d;
        tmplWebViewToolUI.getClass();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(tmplWebViewToolUI);
        g0Var.setTitle("Debug Info");
        d0 d0Var = tmplWebViewToolUI.f89080u3;
        if (d0Var != null) {
            if (d0Var.M1.f88882l0 || tmplWebViewToolUI.Z8()) {
                str = "isFastLoad = false\n";
            } else {
                str = "isFastLoad = true\nisUseCachedData = " + d0Var.R1 + '\n';
            }
            f0Var = oh5.f0.f319900a;
        } else {
            str = "";
            f0Var = null;
        }
        if (f0Var == null) {
            str = str + "isFastLoad = false\n";
        }
        g0Var.s((str + "Pkg Info\uff1a\n") + uk1.l.f373586a.g());
        TextView textView = g0Var.f198408n;
        if (textView != null) {
            textView.setGravity(3);
        }
        g0Var.z(3);
        g0Var.x(tmplWebViewToolUI.getString(R.string.fz1), true, null);
        g0Var.show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/brandservice/ui/timeline/preload/ui/TmplWebViewToolUI$onResetAfterCreate$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
