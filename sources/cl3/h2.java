package cl3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.plugin.repairer.ui.RepairerMagicBootsUI;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class h2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMagicBootsUI f24836d;

    public h2(RepairerMagicBootsUI repairerMagicBootsUI) {
        this.f24836d = repairerMagicBootsUI;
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
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMagicBootsUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RepairerMagicBootsUI repairerMagicBootsUI = this.f24836d;
        c2 c2Var = repairerMagicBootsUI.f;
        if (c2Var == null) {
            kotlin.jvm.internal.o.o("listAdapter");
            throw null;
        }
        String str = (String) c2Var.f24778e.get(i16);
        co.a.makeText(repairerMagicBootsUI.getContext(), "start check " + str, 0).show();
        com.tencent.mm.plugin.magicbrush.j4 j4Var = (com.tencent.mm.plugin.magicbrush.j4) bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        ((t6) j4Var).aa(lowerCase, "", false, new g2(repairerMagicBootsUI));
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerMagicBootsUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
