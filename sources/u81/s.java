package u81;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f371405d;

    public s(w wVar) {
        this.f371405d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/video/cast/SelectDevicesBottomSheet$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f371405d;
        wVar.getClass();
        di5.p pVar = wVar.f371430v;
        if (pVar != null) {
        }
        wVar.e();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/video/cast/SelectDevicesBottomSheet$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
