package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class vm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ an f105055d;

    public vm(an anVar) {
        this.f105055d = anVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initBottomView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        an anVar = this.f105055d;
        int size = anVar.u().f103191e.getSize();
        if (size > 0) {
            if (anVar.B == size) {
                Iterator it = anVar.u().f103191e.getDataListJustForAdapter().iterator();
                while (it.hasNext()) {
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    if (j5Var instanceof sf2.j4) {
                        ((sf2.j4) j5Var).f355428e = false;
                    }
                }
                anVar.j().notifyDataSetChanged();
                anVar.B = 0;
                anVar.S();
            } else {
                Iterator it5 = anVar.u().f103191e.getDataListJustForAdapter().iterator();
                while (it5.hasNext()) {
                    sf2.j5 j5Var2 = (sf2.j5) it5.next();
                    if (j5Var2 instanceof sf2.j4) {
                        ((sf2.j4) j5Var2).f355428e = true;
                    }
                }
                anVar.j().notifyDataSetChanged();
                anVar.B = size;
                anVar.S();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initBottomView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
