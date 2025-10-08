package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.ServicePreference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class q implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ServicePreference f388664d;

    public q(ServicePreference servicePreference) {
        this.f388664d = servicePreference;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        AdapterView.OnItemClickListener onItemClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/openapi/ServicePreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ServicePreference servicePreference = this.f388664d;
        if (servicePreference.L.a(i16)) {
            l lVar = servicePreference.L;
            lVar.f388655e = false;
            lVar.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/ServicePreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (!servicePreference.L.f388655e && (onItemClickListener = servicePreference.N) != null) {
            onItemClickListener.onItemClick(adapterView, view, i16, j16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/ServicePreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
