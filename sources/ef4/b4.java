package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c4 f220903d;

    public b4(c4 c4Var) {
        this.f220903d = c4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribeTipsPanel$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f220903d.f220934c.o();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribeTipsPanel$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
