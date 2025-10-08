package wd3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.model.ProductSectionItem;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderDetailInfoUI f391218d;

    public a(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391218d = mallOrderDetailInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391218d;
        if (id6 == R.id.kkv) {
            ud3.c cVar = mallOrderDetailInfoUI.f144030i.f144019b;
            if (cVar != null) {
                yd3.d.c(mallOrderDetailInfoUI, cVar.f372419d);
                MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, mallOrderDetailInfoUI.f144030i.f144019b.f372416a);
            }
        } else if (view.getId() == R.id.kl_ || view.getId() == R.id.kl9) {
            ArrayList arrayList2 = mallOrderDetailInfoUI.f144030i.f144020c;
            if (arrayList2 != null && arrayList2.size() > 0) {
                if (!(!TextUtils.isEmpty(((ProductSectionItem) mallOrderDetailInfoUI.f144030i.f144020c.get(0)).f144013i) ? yd3.d.c(mallOrderDetailInfoUI, ((ProductSectionItem) mallOrderDetailInfoUI.f144030i.f144020c.get(0)).f144013i) : false)) {
                    yd3.d.b(mallOrderDetailInfoUI, ((ProductSectionItem) mallOrderDetailInfoUI.f144030i.f144020c.get(0)).f144014m);
                }
                MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, ((ProductSectionItem) mallOrderDetailInfoUI.f144030i.f144020c.get(0)).f144009e);
            }
        } else if (view.getId() == R.id.kl8) {
            Bundle input = mallOrderDetailInfoUI.getInput();
            input.putParcelableArrayList("order_product_list", mallOrderDetailInfoUI.f144030i.f144020c);
            input.putInt("key_enter_id", 0);
            input.putString("key_trans_id", mallOrderDetailInfoUI.f144040v);
            input.putString("appname", mallOrderDetailInfoUI.f144030i.f144024g);
            com.tencent.mm.wallet_core.a.d(mallOrderDetailInfoUI, new Bundle());
            MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, mallOrderDetailInfoUI.getResources().getString(R.string.grj));
        } else if (view.getId() == R.id.klp) {
            String string = mallOrderDetailInfoUI.getInput().getString("key_trans_id");
            Bundle input2 = mallOrderDetailInfoUI.getInput();
            input2.putString("key_trans_id", string);
            input2.putInt("key_enter_id", 1);
            com.tencent.mm.plugin.order.model.a aVar = mallOrderDetailInfoUI.f144030i;
            if (aVar != null) {
                input2.putParcelable("transaction_data", aVar.f144018a);
            }
            com.tencent.mm.wallet_core.a.d(mallOrderDetailInfoUI, input2);
            MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, mallOrderDetailInfoUI.getResources().getString(R.string.gri));
        } else if (view.getId() == R.id.kkq) {
            int i16 = MallOrderDetailInfoUI.C;
            e1.z(mallOrderDetailInfoUI, "\u5546\u5bb6\u5df2\u9000\u5168\u6b3e\uff0c\u603b\u4ef7125\u5143\uff0c\u5305\u542b\u5546\u54c1\u4ef7\u683c115\u5143\uff0c\u90ae\u8d3910\u5143\uff0c\u8bf7\u786e\u8ba4\u662f\u5426\u540c\u610f\u901a\u8fc7\u8be5\u5904\u7406\u7ed3\u679c\u3002", mallOrderDetailInfoUI.getString(R.string.gr9), mallOrderDetailInfoUI.getString(R.string.grk), mallOrderDetailInfoUI.getString(R.string.grl), new b(mallOrderDetailInfoUI), new c(mallOrderDetailInfoUI));
        } else if (view.getId() == R.id.h1b) {
            com.tencent.mm.plugin.order.model.a aVar2 = mallOrderDetailInfoUI.f144030i;
            if (aVar2 != null && (str = aVar2.f144023f) != null) {
                mallOrderDetailInfoUI.f144026e = str;
                if (!TextUtils.isEmpty(str)) {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mallOrderDetailInfoUI.f144026e));
                    intent.addFlags(268435456);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent);
                    Collections.reverse(arrayList3);
                    ie0.a.d(mallOrderDetailInfoUI, arrayList3.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "dialPhone", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mallOrderDetailInfoUI.startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(mallOrderDetailInfoUI, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI", "dialPhone", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, mallOrderDetailInfoUI.getResources().getString(R.string.grh));
            }
        } else if (view.getId() == R.id.pr7) {
            r1.f0(mallOrderDetailInfoUI, mallOrderDetailInfoUI.f144030i.f144024g);
            MallOrderDetailInfoUI.L6(mallOrderDetailInfoUI, mallOrderDetailInfoUI.getResources().getString(R.string.grn));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/MallOrderDetailInfoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
