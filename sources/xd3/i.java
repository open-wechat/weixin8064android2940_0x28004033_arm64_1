package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f422804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422805e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f422806f;

    public i(k kVar, Context context, MallTransactionObject mallTransactionObject) {
        this.f422806f = kVar;
        this.f422804d = context;
        this.f422805e = mallTransactionObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallTransactionObject mallTransactionObject = this.f422805e;
        k.b(this.f422806f, this.f422804d, mallTransactionObject.N, mallTransactionObject);
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
