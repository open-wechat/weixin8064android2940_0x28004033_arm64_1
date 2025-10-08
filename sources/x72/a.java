package x72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.view.kc;
import java.util.ArrayList;
import qb2.cd;
import zd2.c6;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f421190d;

    public a(h hVar) {
        this.f421190d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cd cdVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/flashsale/FlashSaleBubbleController$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f421190d;
        kc kcVar = hVar.f208501e;
        k0 k0Var = kcVar instanceof k0 ? (k0) kcVar : null;
        if (k0Var != null && (cdVar = ((c6) hVar.business(c6.class)).Y) != null) {
            s.b(cdVar, hVar.B3(), k0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/flashsale/FlashSaleBubbleController$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
