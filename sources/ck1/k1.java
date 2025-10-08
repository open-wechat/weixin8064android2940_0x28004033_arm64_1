package ck1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizEntranceListUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k1 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizEntranceListUI f24499d;

    public k1(EnterpriseBizEntranceListUI enterpriseBizEntranceListUI) {
        this.f24499d = enterpriseBizEntranceListUI;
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
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "onItemClick position = %s", Integer.valueOf(i16));
        EnterpriseBizEntranceListUI enterpriseBizEntranceListUI = this.f24499d;
        v1 v1Var = (v1) enterpriseBizEntranceListUI.f88593e.f24548e.get(i16);
        if (v1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "item is null.", null);
        } else {
            enterpriseBizEntranceListUI.f88598m.a(v1Var.f24565a);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
