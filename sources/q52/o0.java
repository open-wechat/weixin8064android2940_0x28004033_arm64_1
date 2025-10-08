package q52;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333245d;

    public o0(u0 u0Var) {
        this.f333245d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initOriginType$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f333245d;
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(u0Var.f333282a, u0Var.f333292k);
        int i16 = u0Var.f333291j;
        if (i16 < 0) {
            i16 = 0;
        }
        b0Var.i(i16);
        b0Var.f198850t = new t0(b0Var, u0Var);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initOriginType$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
