package q52;

import android.view.View;
import android.widget.Button;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333243d;

    /* renamed from: e */
    public final /* synthetic */ Button f333244e;

    public n0(u0 u0Var, Button button) {
        this.f333243d = u0Var;
        this.f333244e = button;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$confirmBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button this_apply = this.f333244e;
        kotlin.jvm.internal.o.f(this_apply, "$this_apply");
        u0 u0Var = this.f333243d;
        o9.i iVar = u0Var.f333288g;
        if (iVar != null) {
            iVar.dismiss();
        }
        di5.a aVar = u0Var.f333299r;
        if (aVar != null) {
            aVar.invoke();
        }
        u0Var.c(this_apply, "view_clk");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$confirmBtn$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
