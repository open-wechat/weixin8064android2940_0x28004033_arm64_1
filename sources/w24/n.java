package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.ServiceAppUI;
import com.tencent.mm.plugin.subapp.ui.openapi.ServicePreference;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ServiceAppUI f388658d;

    public n(ServiceAppUI serviceAppUI) {
        this.f388658d = serviceAppUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ServiceAppUI serviceAppUI = this.f388658d;
        ServicePreference servicePreference = serviceAppUI.f162507f;
        if (servicePreference == null) {
            m2.e("MicroMsg.ServiceAppUI", "wx onItemClick wxServicePref null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        com.tencent.mm.pluginsdk.model.app.m mVar = (i16 < 0 || i16 >= servicePreference.L.getCount()) ? null : (com.tencent.mm.pluginsdk.model.app.m) servicePreference.L.getItem(i16);
        if (mVar == null) {
            m2.e("MicroMsg.ServiceAppUI", "wx onItemClick app is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            m2.j("MicroMsg.ServiceAppUI", "onItemClick, jumpType[%d], package[%s], appid[%s]", Integer.valueOf(mVar.f250673q1), mVar.field_packageName, mVar.field_appId);
            ServiceAppUI.M6(serviceAppUI, mVar);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
