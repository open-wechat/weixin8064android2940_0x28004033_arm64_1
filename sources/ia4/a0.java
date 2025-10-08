package ia4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268933d;

    public a0(l0 l0Var) {
        this.f268933d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f268933d;
        com.tencent.mm.plugin.transvoice.model.g gVar = l0Var.f268967f;
        gVar.f165423u = 1;
        l0Var.P = true;
        if (l0Var.I) {
            l0Var.I = false;
            gVar.f165421s = 0;
            gVar.f165417o = System.currentTimeMillis();
            com.tencent.mm.plugin.transvoice.model.e eVar = l0Var.f268982w;
            if (eVar != null) {
                eVar.b(false, true);
            }
            View view2 = l0Var.f268974p;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$4$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$4$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            q3 q3Var = l0Var.L;
            if (q3Var != null) {
                q3Var.removeMessages(5000);
            }
            e4 e4Var = l0Var.H;
            if (e4Var != null) {
                e4Var.d();
            }
            MMEditText mMEditText = l0Var.f268972n;
            if (mMEditText != null) {
                mMEditText.setText(l0Var.f268984x0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$4$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
