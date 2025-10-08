package cl3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.repairer.ui.RepairerUDRUI;
import com.tencent.mm.udr.api.CheckParameterModel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i5 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUDRUI f24852d;

    public i5(RepairerUDRUI repairerUDRUI) {
        this.f24852d = repairerUDRUI;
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
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerUDRUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RepairerUDRUI repairerUDRUI = this.f24852d;
        d5 d5Var = repairerUDRUI.f;
        if (d5Var == null) {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
        String str = (String) d5Var.f24796e.get(i16);
        co.a.makeText(repairerUDRUI.getContext(), "start check " + str, 0).show();
        wv4.h hVarGa = ((com.tencent.mm.udr.v0) ((com.tencent.mm.udr.c0) bv4.n0.c(com.tencent.mm.udr.c0.class))).ga(str);
        ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(new CheckParameterModel(str, null, 1000, hVarGa != null ? hVarGa.getParameter() : null), new h5(repairerUDRUI));
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerUDRUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
