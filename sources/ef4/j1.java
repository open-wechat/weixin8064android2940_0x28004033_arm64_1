package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f221013d;

    public j1(com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f221013d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$showTaxCutConfirmHalfPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "click close", null);
        this.f221013d.z();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$showTaxCutConfirmHalfPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
