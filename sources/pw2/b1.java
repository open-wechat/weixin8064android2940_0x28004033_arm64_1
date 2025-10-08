package pw2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public static final b1 f331261d = new b1();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iw2.t tVarYa = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya();
        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).fa(((iw2.i) ((LinkedList) tVarYa.y9(0, 1)).get(0)).field_sessionId);
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
