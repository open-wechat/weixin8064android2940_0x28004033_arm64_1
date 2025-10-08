package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331259d;

    public a1(TestUI testUI) {
        this.f331259d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cw2.m0 m0Var = (cw2.m0) bv4.n0.c(cw2.m0.class);
        TestUI testUI = this.f331259d;
        m0Var.fa(testUI, testUI.f133546f, testUI.f133545e, 0, null, null);
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
