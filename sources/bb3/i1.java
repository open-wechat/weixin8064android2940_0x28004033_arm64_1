package bb3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.WeCheckBox;
import com.tencent.mm.plugin.mv.ui.shake.MusicMainUINew;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import java.util.ArrayList;
import vj.i9;

/* loaded from: classes9.dex */
public class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f14029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeCheckBox f14030e;

    public i1(WeCheckBox weCheckBox, j1 j1Var) {
        this.f14030e = weCheckBox;
        this.f14029d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/WeCheckBox$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCheckBox weCheckBox = this.f14030e;
        boolean z16 = !weCheckBox.f142077r;
        weCheckBox.f142077r = z16;
        j1 j1Var = this.f14029d;
        if (j1Var != null) {
            com.tencent.mm.plugin.mv.ui.shake.c cVar = (com.tencent.mm.plugin.mv.ui.shake.c) j1Var;
            iv0.r rVar = cVar.f142121a;
            if (rVar == null) {
                int i16 = MusicMainUINew.I;
                m2.e("MusicMainUINew", "musicWrapper is null, do nothing", null);
            } else if (z16) {
                int i17 = MusicMainUINew.I;
                MusicMainUINew musicMainUINew = cVar.f142122b;
                musicMainUINew.L6(rVar, true);
                musicMainUINew.f142098t = true;
            } else {
                k8 k8Var = (k8) ((i9) bv4.n0.c(i9.class));
                if (rVar.f272608e.equals(k8Var.Fa(rVar.f272607d))) {
                    k8Var.Zb();
                }
            }
        }
        if (weCheckBox.f142077r) {
            weCheckBox.setImageResource(R.raw.icons_outlined_pause_white);
        } else {
            weCheckBox.setImageResource(R.raw.icons_outlined_playbtn_white);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/WeCheckBox$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
