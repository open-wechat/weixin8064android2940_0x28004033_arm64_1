package w24;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.openapi.AddAppUI;
import com.tencent.mm.pluginsdk.model.app.l5;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddAppUI f388643d;

    public c(AddAppUI addAppUI) {
        this.f388643d = addAppUI;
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
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/openapi/AddAppUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AddAppUI addAppUI = this.f388643d;
        com.tencent.mm.pluginsdk.model.app.m mVarT = addAppUI.f162500f.T(i16);
        addAppUI.getClass();
        mVarT.field_status = 0;
        mVarT.field_modifyTime = System.currentTimeMillis();
        l5.ga().update(mVarT, new String[0]);
        addAppUI.initView();
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/openapi/AddAppUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
