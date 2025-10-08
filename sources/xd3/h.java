package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import tw4.e1;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f422803e;

    public h(k kVar, MallTransactionObject mallTransactionObject, Context context) {
        this.f422802d = mallTransactionObject;
        this.f422803e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        MallTransactionObject mallTransactionObject = this.f422802d;
        boolean zK0 = x8.K0(mallTransactionObject.C);
        Context context = this.f422803e;
        if (!zK0) {
            linkedList2.add(0);
            linkedList.add(context.getString(R.string.f49320kt3));
        }
        if (!x8.K0(mallTransactionObject.D)) {
            linkedList2.add(1);
            linkedList.add(context.getString(R.string.f49321kt4));
        }
        if (!x8.K0(mallTransactionObject.N)) {
            linkedList2.add(2);
            linkedList.add(context.getString(R.string.kt6));
        }
        if (linkedList2.size() == 1) {
            ud3.g.b(((Integer) linkedList2.get(0)).intValue(), context, mallTransactionObject);
            ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            e1.d(this.f422803e, null, linkedList, linkedList2, null, true, new g(this));
            ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
