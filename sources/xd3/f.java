package xd3;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f422798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallTransactionObject f422799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f422800f;

    public f(k kVar, Bitmap bitmap, MallTransactionObject mallTransactionObject) {
        this.f422800f = kVar;
        this.f422798d = bitmap;
        this.f422799e = mallTransactionObject;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f422800f;
        com.tencent.mm.wallet_core.ui.w wVar = kVar.f422810a;
        if (wVar != null) {
            wVar.f200892e = this.f422799e.f144005y;
            Bitmap bitmap = this.f422798d;
            wVar.f200889b = bitmap;
            wVar.f200890c = bitmap;
            d5 d5Var = wVar.f200895h;
            if (d5Var != null && d5Var.isShowing()) {
                wVar.d();
            }
            kVar.f422810a.c(view, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/DefaultOrderPrefFactory$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
