package o91;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f317384d;

    public e(i iVar) {
        this.f317384d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView$onCreateView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f317384d;
        ArrayList arrayListG = i.G(iVar, false);
        kb1.y listener = iVar.getListener();
        if (listener != null) {
            kb1.y.b(listener, 2, arrayListG, 0, false, 12, null);
        }
        com.tencent.mm.plugin.appbrand.y yVar = iVar.f317398x0;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
        iVar.o(yVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView$onCreateView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
