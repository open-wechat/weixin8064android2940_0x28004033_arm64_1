package pl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f328242d;

    public j2(l2 l2Var) {
        this.f328242d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerHonorRiskDebugUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        float fA = rt4.c.f349562a.a();
        AppCompatActivity activity = this.f328242d.getActivity();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
        b4Var.f198353c = String.valueOf(fA);
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerHonorRiskDebugUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
