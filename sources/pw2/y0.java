package pw2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d */
    public static final y0 f331350d = new y0();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((cw2.m0) bv4.n0.c(cw2.m0.class)).da();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
