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
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s20 f384589d;

    /* renamed from: e */
    public final /* synthetic */ e f384590e;

    public c(e eVar, s20 s20Var) {
        this.f384590e = eVar;
        this.f384589d = s20Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/widget/CardWidgetCommon$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s20 s20Var = this.f384589d;
        boolean zK0 = x8.K0(s20Var.f409537w);
        e eVar = this.f384590e;
        if (!zK0 && !x8.K0(s20Var.f409538x)) {
            ((w6) ((f5) n0.c(f5.class))).vb(eVar.f384582b, s20Var.f409537w, s20Var.f409538x, false, 16, a0.g(3));
        } else if (!x8.K0(s20Var.f409530p)) {
            um1.d.d(eVar.f384581a.g(), s20Var.f409530p, s20Var.f409531q, 1028, 0);
        } else if (!x8.K0(s20Var.f409524g)) {
            um1.d.j((MMActivity) eVar.f384582b, s20Var.f409524g, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/widget/CardWidgetCommon$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
