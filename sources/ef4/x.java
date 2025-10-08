package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f221116d;

    public x(c0 c0Var) {
        this.f221116d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("WeCoinConsumePanel", "click balance button", null);
        c0 c0Var = this.f221116d;
        c0Var.f220908b.f220946d.invoke(c0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumePanel$bindAction$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
