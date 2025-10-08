package cl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final u3 f24978d = new u3();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUiTest("KindaDemoUI");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerPayDebugUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
