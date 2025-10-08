package kb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f288070d;

    /* renamed from: e */
    public final /* synthetic */ String f288071e;

    /* renamed from: f */
    public final /* synthetic */ o f288072f;

    public n(o oVar, z zVar, String str) {
        this.f288072f = oVar;
        this.f288070d = zVar;
        this.f288071e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/permission/jsauth/AppBrandJsApiUserAuth$6$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f288072f;
        com.tencent.mm.plugin.appbrand.y yVar = oVar.f288074e;
        this.f288070d.k(yVar, this.f288071e, (q1) yVar.B(q1.class)).l(oVar.f288074e);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/permission/jsauth/AppBrandJsApiUserAuth$6$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
