package vm1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;
import um1.a0;
import wq4.s20;

/* loaded from: classes13.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s20 f384587d;

    /* renamed from: e */
    public final /* synthetic */ e f384588e;

    public b(e eVar, s20 s20Var) {
        this.f384588e = eVar;
        this.f384587d = s20Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/widget/CardWidgetCommon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s20 s20Var = this.f384587d;
        boolean zK0 = x8.K0(s20Var.f409534t);
        e eVar = this.f384588e;
        if (!zK0) {
            ((w6) ((f5) n0.c(f5.class))).Hb(eVar.f384582b, s20Var.f409534t, 16, a0.g(3));
        } else if (!x8.K0(s20Var.f409530p)) {
            um1.d.d(eVar.f384581a.g(), s20Var.f409530p, s20Var.f409531q, 1028, 0);
        } else if (!x8.K0(s20Var.f409524g)) {
            um1.d.j((MMActivity) eVar.f384582b, s20Var.f409524g, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/widget/CardWidgetCommon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
