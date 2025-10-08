package dw1;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f216818d;

    public m(s sVar) {
        this.f216818d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m14.g.a(8);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1063;
        b5 b5Var = (b5) n0.c(b5.class);
        AppCompatActivity activity = this.f216818d.getActivity();
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wesports_appbrand_path_appid_and, "wxff244f6b82a094d2", true);
        String strFa2 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wesports_appbrand_path_profile_and, "pages/whole/match/main.html?spm=59.2486.2570", true);
        kotlin.jvm.internal.o.f(strFa2, "getExpt(...)");
        ((oc) b5Var).Fa(activity, null, strFa, 0, 0, strFa2, appBrandStatObject);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
