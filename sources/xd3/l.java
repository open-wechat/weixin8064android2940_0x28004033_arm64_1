package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallTransactionObject f422811d;

    /* renamed from: e */
    public final /* synthetic */ Context f422812e;

    public l(n nVar, MallTransactionObject mallTransactionObject, Context context) {
        this.f422811d = mallTransactionObject;
        this.f422812e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/FetchOrderPrefFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallTransactionObject mallTransactionObject = this.f422811d;
        if (!x8.K0(mallTransactionObject.C)) {
            r1.c0(this.f422812e, mallTransactionObject.C);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/FetchOrderPrefFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
