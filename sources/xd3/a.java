package xd3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f422791e;

    public a(k kVar, MallTransactionObject mallTransactionObject, Context context) {
        this.f422790d = mallTransactionObject;
        this.f422791e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MallTransactionObject mallTransactionObject = this.f422790d;
        if (!x8.K0(mallTransactionObject.C)) {
            r1.c0(this.f422791e, mallTransactionObject.C);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
