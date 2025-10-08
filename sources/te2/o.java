package te2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.x24;
import wq4.xr1;

/* loaded from: classes.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f363989d;

    /* renamed from: e */
    public final /* synthetic */ c3 f363990e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f363991f;

    public o(w wVar, c3 c3Var, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f363989d = wVar;
        this.f363990e = c3Var;
        this.f363991f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftSelectorPanel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c3 c3Var = this.f363990e;
        LinkedList linkedListV = c3Var.v();
        w wVar = this.f363989d;
        o2 o2Var = wVar.f364094a;
        f fVar = o2Var.f363997f;
        xr1 xr1Var = fVar != null ? ((x0) fVar).f364125z : null;
        String str = wVar.f364095b;
        if (xr1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "saveLotteryGiftSelectorResult but prizeMethod is null", null);
        }
        if (xr1Var != null && xr1Var.getInteger(0) == 2) {
            f fVar2 = o2Var.f363997f;
            if (fVar2 != null) {
                x24 x24Var = (x24) xr1Var.getCustom(2);
                Integer numValueOf = Integer.valueOf(x24Var != null ? x24Var.getInteger(0) : 0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedListV) {
                    if (((t2) obj).f364069a) {
                        arrayList2.add(obj);
                    }
                }
                ((x0) fVar2).L(numValueOf, arrayList2);
            }
        } else {
            StringBuilder sb6 = new StringBuilder("saveLotteryGiftSelectorResult but prize_type:");
            sb6.append(xr1Var != null ? Integer.valueOf(xr1Var.getInteger(0)) : null);
            sb6.append(" is error!");
            com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        }
        f fVar3 = wVar.f364094a.f363997f;
        wVar.b(fVar3 != null ? ((x0) fVar3).f364125z : null, c3Var.v());
        this.f363991f.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftSelectorPanel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
