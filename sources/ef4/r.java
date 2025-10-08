package ef4;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import wq4.fy6;
import wq4.si3;

/* loaded from: classes10.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f221069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ si3 f221070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f221071f;

    public r(s sVar, si3 si3Var, ArrayList arrayList) {
        this.f221069d = sVar;
        this.f221070e = si3Var;
        this.f221071f = arrayList;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$updatePriceItem$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        s sVar = this.f221069d;
        d dVar = sVar.f221085h;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("mSecondAdapter");
            throw null;
        }
        if (dVar.f220939f && i16 == 2) {
            View view2 = sVar.f221086i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            if (((CheckBox) view2.findViewById(R.id.lmb)).isChecked()) {
                p0 p0Var = new p0(sVar.f221078a, new r0(this.f221070e.f409887h.f397773f, sVar.f221083f, new i(sVar)));
                p0Var.f221057h.e();
                p0Var.f221052c.A();
                WalletFormView walletFormView = p0Var.f221055f;
                if (walletFormView == null) {
                    kotlin.jvm.internal.o.o("inputArea");
                    throw null;
                }
                walletFormView.post(new o0(p0Var));
            } else {
                sVar.b();
            }
        } else {
            Object obj = this.f221071f.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            s.a(sVar, (fy6) obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$updatePriceItem$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
