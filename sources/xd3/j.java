package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.order.model.MallOrderDetailObject$HelpCenter;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f422807d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422808e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f422809f;

    public j(k kVar, Context context, MallTransactionObject mallTransactionObject) {
        this.f422809f = kVar;
        this.f422807d = context;
        this.f422808e = mallTransactionObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() instanceof MallOrderDetailObject$HelpCenter) {
            k.b(this.f422809f, this.f422807d, ((MallOrderDetailObject$HelpCenter) view.getTag()).f143976e, this.f422808e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
