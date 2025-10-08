package y62;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.jo1;
import wq4.wr4;

/* loaded from: classes3.dex */
public final class um implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vm f431919d;

    /* renamed from: e */
    public final /* synthetic */ wr4 f431920e;

    public um(vm vmVar, wr4 wr4Var) {
        this.f431919d = vmVar;
        this.f431920e = wr4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vm vmVar = this.f431919d;
        String str = vmVar.f431995m;
        StringBuilder sb6 = new StringBuilder("bubble click, giftId = ");
        wr4 wr4Var = this.f431920e;
        jo1 jo1Var = (jo1) wr4Var.getCustom(1);
        sb6.append(jo1Var != null ? jo1Var.getString(0) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        jo1 jo1Var2 = (jo1) wr4Var.getCustom(1);
        if (jo1Var2 != null && (string = jo1Var2.getString(0)) != null) {
            String str2 = string.length() > 0 ? string : null;
            if (str2 != null) {
                aj0.b bVar = aj0.b.T1;
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", str2);
                bundle.putBoolean("PARAM_FINDER_LIVE_GIFT_IS_PKG", true);
                vmVar.L3(bVar, bundle);
            }
        }
        vm.O3(vmVar);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
