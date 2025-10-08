package rz2;

import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.Collections;
import kz2.r;

/* loaded from: classes10.dex */
public class e implements j7 {

    /* renamed from: d */
    public final /* synthetic */ LabelSearchUI f351164d;

    public e(LabelSearchUI labelSearchUI) {
        this.f351164d = labelSearchUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        ArrayList arrayList;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        LabelSearchUI labelSearchUI = this.f351164d;
        if (zIsEmpty) {
            labelSearchUI.f134897e.setVisibility(4);
        } else {
            labelSearchUI.f134897e.setVisibility(0);
        }
        c cVar = labelSearchUI.f134904o;
        SparseArray sparseArray = cVar.f351162u;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        boolean z16 = x8.f182599a;
        String str2 = str == null ? "" : str;
        cVar.f351157p = str2;
        if (x8.K0(str2)) {
            cVar.x(cVar.f351155n);
        } else {
            cVar.x(r.aa().i2(str));
        }
        if (labelSearchUI.f134899g == 1) {
            if (!x8.K0(str) && (arrayList = labelSearchUI.f134904o.f351148d) != null && arrayList.size() != 0) {
                View view = labelSearchUI.f134906q;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$4", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$4", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            labelSearchUI.f134903n.setText(labelSearchUI.getResources().getString(R.string.wm));
            labelSearchUI.f134902m = false;
            View view2 = labelSearchUI.f134906q;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$4", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$4", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        z3 z3Var = this.f351164d.f134907r;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
