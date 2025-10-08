package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f221026d;

    public l0(p0 p0Var) {
        this.f221026d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinCustomAmountInputDialog$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f221026d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinCustomAmountInputDialog$bindAction$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
