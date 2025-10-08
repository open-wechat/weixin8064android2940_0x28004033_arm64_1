package o91;

import android.view.View;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;
import java.util.Iterator;
import lb1.l0;

/* loaded from: classes8.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f317413d;

    public q(c0 c0Var) {
        this.f317413d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$onCreateView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f317413d;
        wd1.s sVar = c0Var.L;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
        if (sVar.b()) {
            wd1.s sVar2 = c0Var.L;
            if (sVar2 == null) {
                kotlin.jvm.internal.o.o("userAgreementComponent");
                throw null;
            }
            zA = sVar2.a();
        } else {
            zA = true;
        }
        if (!zA) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$onCreateView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        di5.l onAccept = c0Var.getOnAccept();
        wd1.s sVar3 = c0Var.L;
        if (sVar3 == null) {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
        onAccept.invoke(Boolean.valueOf(sVar3.a()));
        l0 l0Var = c0Var.K;
        if (l0Var == null) {
            kotlin.jvm.internal.o.o("mItemAdapter");
            throw null;
        }
        Iterator it = l0Var.f297215e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PhoneItem phoneItem = (PhoneItem) it.next();
            if (phoneItem.f82310o) {
                c0Var.getOnPhoneItemSelect().invoke(phoneItem);
                break;
            }
        }
        c0Var.o(c0Var.f317378w);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$onCreateView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
