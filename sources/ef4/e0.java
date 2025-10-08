package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f220957d;

    public e0(f0 f0Var) {
        this.f220957d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumeTipsPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f220957d.f220967a.o();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinConsumeTipsPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
