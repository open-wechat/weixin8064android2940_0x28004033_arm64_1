package et2;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class c implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c f223840d = new c();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j0 j0Var;
        String str = (String) obj;
        i0 i0Var = n.f223861r;
        if (str.equals(i0Var.getValue())) {
            return;
        }
        i0Var.setValue(str);
        Iterator it = n.f223852f.iterator();
        while (it.hasNext()) {
            x xVar = (x) n.f223851e.get((o) it.next());
            if (!wk5.i0.o((xVar == null || (j0Var = xVar.f223893p) == null) ? null : (String) j0Var.getValue(), str, false, 2, null)) {
                if (xVar != null) {
                    int i16 = str.length() == 0 ? 8 : 0;
                    TextView textView = xVar.f223890m;
                    if (textView != null) {
                        textView.setText(str);
                    }
                    if (xVar.f223884d.a()) {
                        LinearLayout linearLayout = xVar.f223889i;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(i16);
                        }
                    } else {
                        LinearLayout linearLayout2 = xVar.f223889i;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    }
                }
                j0 j0Var2 = xVar != null ? xVar.f223893p : null;
                if (j0Var2 != null) {
                    j0Var2.setValue(str);
                }
            }
        }
    }
}
