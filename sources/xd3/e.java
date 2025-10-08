package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f422796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422797e;

    public e(k kVar, Context context, MallTransactionObject mallTransactionObject) {
        this.f422796d = context;
        this.f422797e = mallTransactionObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f422796d;
        String string = context.getString(R.string.f48617hz4);
        Context context2 = this.f422796d;
        e1.z(context, string, context2.getString(R.string.f46511xy), context2.getString(R.string.f48625i11), context2.getString(R.string.f46319sg), new c(this), new d(this));
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
