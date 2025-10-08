package xd3;

import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.ui.base.preference.h0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f422793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f422794f;

    public b(k kVar, MallTransactionObject mallTransactionObject, s sVar, com.tencent.mm.ui.base.preference.r rVar) {
        this.f422792d = mallTransactionObject;
        this.f422793e = sVar;
        this.f422794f = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        MallTransactionObject mallTransactionObject = this.f422792d;
        sb6.append(mallTransactionObject.f143987n);
        sb6.append("\n");
        sb6.append(mallTransactionObject.f143988o);
        this.f422793e.T(sb6.toString());
        ((h0) this.f422794f).notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
