package o91;

import android.view.View;
import java.util.ArrayList;
import wd1.h1;

/* loaded from: classes8.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f317386d;

    public f(i iVar) {
        this.f317386d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView$onCreateView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f317386d;
        wd1.s sVar = iVar.A;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
        if (sVar.b()) {
            wd1.s sVar2 = iVar.A;
            if (sVar2 == null) {
                kotlin.jvm.internal.o.o("userAgreementComponent");
                throw null;
            }
            zA = sVar2.a();
        } else {
            zA = true;
        }
        if (!zA) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView$onCreateView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ArrayList arrayListG = i.G(iVar, true);
        kb1.y listener = iVar.getListener();
        if (listener != null) {
            h1 selectedItem = iVar.getSelectedItem();
            int i16 = selectedItem != null ? selectedItem.f390668h : 0;
            wd1.s sVar3 = iVar.A;
            if (sVar3 == null) {
                kotlin.jvm.internal.o.o("userAgreementComponent");
                throw null;
            }
            listener.a(1, arrayListG, i16, sVar3.a());
        }
        com.tencent.mm.plugin.appbrand.y yVar = iVar.f317398x0;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
        iVar.o(yVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView$onCreateView$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
