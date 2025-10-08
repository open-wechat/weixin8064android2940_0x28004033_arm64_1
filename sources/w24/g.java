package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.AppPreference;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppPreference f388649d;

    public g(AppPreference appPreference) {
        this.f388649d = appPreference;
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
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/openapi/AppPreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AppPreference appPreference = this.f388649d;
        if (appPreference.L.c(i16)) {
            e eVar = appPreference.L;
            eVar.f388646e = false;
            eVar.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/AppPreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (appPreference.L.f388646e) {
            AdapterView.OnItemClickListener onItemClickListener = appPreference.N;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i16, j16);
            }
        } else {
            AdapterView.OnItemClickListener onItemClickListener2 = appPreference.M;
            if (onItemClickListener2 != null) {
                onItemClickListener2.onItemClick(adapterView, view, i16, j16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/AppPreference$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
