package cb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f21700d;

    public w(x xVar) {
        this.f21700d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandCapsuleTipsView$initImpl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f21700d;
        View view2 = xVar.f21707f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandCapsuleTipsView$initImpl$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandCapsuleTipsView$initImpl$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        HalfScreenConfig halfScreenConfig = xVar.f21705d.a0().D1;
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener = halfScreenConfig.S;
        if (weAppHalfScreenHeaderTipsListener != null) {
            weAppHalfScreenHeaderTipsListener.a();
        }
        halfScreenConfig.R = "";
        halfScreenConfig.S = null;
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandCapsuleTipsView$initImpl$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
