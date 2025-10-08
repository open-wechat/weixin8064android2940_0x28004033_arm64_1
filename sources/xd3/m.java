package xd3;

import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.ui.base.preference.h0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallTransactionObject f422813d;

    /* renamed from: e */
    public final /* synthetic */ s f422814e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f422815f;

    public m(n nVar, MallTransactionObject mallTransactionObject, s sVar, com.tencent.mm.ui.base.preference.r rVar) {
        this.f422813d = mallTransactionObject;
        this.f422814e = sVar;
        this.f422815f = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/FetchOrderPrefFactory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        MallTransactionObject mallTransactionObject = this.f422813d;
        sb6.append(mallTransactionObject.f143987n);
        sb6.append("\n");
        sb6.append(mallTransactionObject.f143988o);
        this.f422814e.T(sb6.toString());
        ((h0) this.f422815f).notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/FetchOrderPrefFactory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
