package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.xl0;

/* loaded from: classes13.dex */
public class d2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavFilterUI f94990d;

    public d2(FavFilterUI favFilterUI) {
        this.f94990d = favFilterUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        w02.g gVar = (w02.g) view.getTag();
        FavFilterUI favFilterUI = this.f94990d;
        if (gVar != null && gVar.f388165a != null) {
            int i17 = FavFilterUI.G;
            favFilterUI.Q6(2, i16, false);
            favFilterUI.f94801y.e((xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(favFilterUI.getContext(), 17, xl0.class));
        }
        int i18 = favFilterUI.f94784e;
        if (1 == i18) {
            if (gVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on item click, holder is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            } else if (gVar.f388165a == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on item click, info is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            } else {
                ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).aa(favFilterUI.getContext(), favFilterUI.f94786g, gVar.f388165a, R.string.ya, false, new b2(this, gVar));
            }
        } else if (2 != i18) {
            favFilterUI.f94792p.onItemClick(adapterView, view, i16, j16);
            if (gVar.f388165a != null) {
                rg0.j1.e().j(new c2(this, gVar, i16));
            }
        } else if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on item click, holder is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        } else if (gVar.f388165a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on item click, info is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_fav_result_local_id", gVar.f388165a.field_localId);
            favFilterUI.setResult(-1, intent);
            favFilterUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavFilterUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
