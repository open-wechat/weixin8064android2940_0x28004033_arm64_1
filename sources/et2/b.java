package et2;

import android.widget.ImageButton;
import android.widget.TextView;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class b implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f223839d = new b();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j0 j0Var;
        Integer num = (Integer) obj;
        i0 i0Var = n.f223860q;
        if (kotlin.jvm.internal.o.b(num, i0Var.getValue())) {
            return;
        }
        i0Var.setValue(num);
        Iterator it = n.f223852f.iterator();
        while (it.hasNext()) {
            x xVar = (x) n.f223851e.get((o) it.next());
            if (!kotlin.jvm.internal.o.b((xVar == null || (j0Var = xVar.f223892o) == null) ? null : (Integer) j0Var.getValue(), num)) {
                if (xVar != null) {
                    kotlin.jvm.internal.o.d(num);
                    int iIntValue = num.intValue();
                    a[] aVarArr = a.f223838d;
                    if (iIntValue == 2) {
                        ImageButton imageButton = xVar.f223887g;
                        if (imageButton != null) {
                            imageButton.setSelected(true);
                        }
                        ImageButton imageButton2 = xVar.f223887g;
                        if (imageButton2 != null) {
                            imageButton2.setEnabled(false);
                        }
                        TextView textView = xVar.f223888h;
                        if (textView != null) {
                            textView.setClickable(false);
                        }
                        xVar.f223891n = 2;
                    } else if (iIntValue == 1) {
                        ImageButton imageButton3 = xVar.f223887g;
                        if (imageButton3 != null) {
                            imageButton3.setSelected(true);
                        }
                        ImageButton imageButton4 = xVar.f223887g;
                        if (imageButton4 != null) {
                            imageButton4.setEnabled(true);
                        }
                        TextView textView2 = xVar.f223888h;
                        if (textView2 != null) {
                            textView2.setClickable(true);
                        }
                        xVar.f223891n = 1;
                    } else {
                        ImageButton imageButton5 = xVar.f223887g;
                        if (imageButton5 != null) {
                            imageButton5.setSelected(false);
                        }
                        ImageButton imageButton6 = xVar.f223887g;
                        if (imageButton6 != null) {
                            imageButton6.setEnabled(true);
                        }
                        TextView textView3 = xVar.f223888h;
                        if (textView3 != null) {
                            textView3.setClickable(true);
                        }
                    }
                }
                j0 j0Var2 = xVar != null ? xVar.f223892o : null;
                if (j0Var2 != null) {
                    j0Var2.setValue(num);
                }
            }
        }
        ((m) n.f223868y).invoke();
    }
}
