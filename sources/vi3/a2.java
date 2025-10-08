package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n2 f382471d;

    public a2(n2 n2Var) {
        this.f382471d = n2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        n0 n0Var = (n0) obj;
        StringBuilder sb6 = new StringBuilder("hintText change >> ");
        sb6.append(n0Var.f382640a);
        sb6.append(", ");
        String str = n0Var.f382642c;
        sb6.append(str);
        sb6.append(", ");
        int i16 = n0Var.f382641b;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordHintPlugin", sb6.toString(), null);
        n2 n2Var = this.f382471d;
        int i17 = n0Var.f382640a;
        if (i17 == 1) {
            if (i16 == 1) {
                n2Var.b().setVisibility(4);
                kotlinx.coroutines.q2 q2Var = n2Var.f382650m;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    return;
                }
                return;
            }
            if (i16 != 2) {
                if (i16 != 3) {
                    n2Var.getClass();
                    return;
                } else {
                    n2Var.c(str);
                    return;
                }
            }
            if (n2Var.a().getVisibility() != 0) {
                n2Var.b().setText(str);
                n2Var.b().setVisibility(0);
                return;
            }
            return;
        }
        if (i17 != 2) {
            return;
        }
        if (i16 != 1) {
            n2Var.getClass();
            return;
        }
        kotlinx.coroutines.q2 q2Var2 = n2Var.f382649i;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var3 = n2Var.f382649i;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        View viewA = n2Var.a();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordHintPlugin", "dismissPermissionHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordHintPlugin", "dismissPermissionHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
