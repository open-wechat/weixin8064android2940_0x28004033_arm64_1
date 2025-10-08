package th1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b1 f364557d;

    public x0(b1 b1Var) {
        this.f364557d = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b2 b2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b1 b1Var = this.f364557d;
        ft4.f fVarJ3 = b1Var.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(new d(e.f364446g, null));
        }
        ft4.f fVarJ32 = b1Var.J3();
        if (fVarJ32 != null && (b2Var = (b2) fVarJ32.getState()) != null) {
            o3 o3Var = new o3(b1Var.getActivity(), 0, 0, false);
            View viewInflate = LayoutInflater.from(b1Var.getActivity()).inflate(R.layout.dq1, (ViewGroup) null);
            boolean z16 = b2Var.f364427n.size() == b2Var.f364426m.size();
            TextView textView = (TextView) viewInflate.findViewById(R.id.riu);
            if (z16) {
                textView.setText(R.string.mfg);
            } else {
                textView.setText(R.string.mfi);
            }
            ((Button) viewInflate.findViewById(R.id.ris)).setOnClickListener(new z0(o3Var));
            ((Button) viewInflate.findViewById(R.id.rit)).setOnClickListener(new a1(o3Var, z16, b1Var, b2Var));
            o3Var.k(viewInflate, 0, 0);
            o3Var.A();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
