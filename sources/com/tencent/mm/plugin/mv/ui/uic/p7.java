package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142545d;

    public p7(xa3.u uVar) {
        this.f142545d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC$initLocalPostStats$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Long l16 = this.f142545d.f421964a;
        if (l16 != null) {
            FinderItem finderItemF = dl2.t.f214868a.f(l16.longValue());
            if (finderItemF != null) {
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                im2.e0.f270956a.q(finderItemF);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvShareUIC$initLocalPostStats$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
