package tm1;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.s0;
import com.tencent.mm.plugin.card.ui.s4;
import gm1.t0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f365772d;

    public f0(g0 g0Var) {
        this.f365772d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof om1.p)) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        g0 g0Var = this.f365772d;
        s4 s4Var = g0Var.f365826a;
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89561h = false;
        om1.p pVar = (om1.p) view.getTag();
        if (pVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ArrayList arrayList2 = pVar.f320897d;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = pVar.f320894a;
        if (str != null && str.equals(jVar.a())) {
            View view2 = g0Var.f365779h;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((com.tencent.mm.plugin.card.ui.b0) g0Var.f365826a).e();
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (TextUtils.isEmpty(pVar.f320894a) && TextUtils.isEmpty(jVar.a())) {
            View view3 = g0Var.f365779h;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((com.tencent.mm.plugin.card.ui.b0) g0Var.f365826a).e();
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ArrayList arrayListH = nm1.f.h(pVar.f320895b);
        if (arrayListH.size() > 0) {
            z16 = false;
            for (int i16 = 0; i16 < arrayListH.size(); i16++) {
                om1.p pVar2 = (om1.p) arrayListH.get(i16);
                String str2 = pVar2.f320894a;
                if ((str2 == null || !str2.equals(pVar.f320894a)) && !(TextUtils.isEmpty(pVar2.f320894a) && TextUtils.isEmpty(pVar.f320894a))) {
                    pVar2.f320898e = false;
                    arrayListH.set(i16, pVar2);
                } else {
                    pVar2.f320898e = true;
                    if (!pVar2.f320899f) {
                        pVar2.f320899f = true;
                        z16 = true;
                    }
                    arrayListH.set(i16, pVar2);
                }
            }
        } else {
            z16 = false;
        }
        ShareCardInfo shareCardInfoX0 = t0.Sa().x0((String) pVar.f320897d.get(0));
        if (shareCardInfoX0 != null) {
            com.tencent.mm.plugin.card.ui.b0 b0Var = (com.tencent.mm.plugin.card.ui.b0) g0Var.f365826a;
            b0Var.E = shareCardInfoX0;
            s0 s0Var = b0Var.T;
            if (s0Var != null) {
                CardDetailUI cardDetailUI = ((com.tencent.mm.plugin.card.ui.q) s0Var).f89746a;
                cardDetailUI.f89393g = shareCardInfoX0;
                String strG = shareCardInfoX0.g();
                cardDetailUI.f89394h = strG;
                cardDetailUI.A.f89727c = strG;
            }
            b0Var.e();
        }
        if (z16) {
            s4 s4Var2 = g0Var.f365826a;
            if (((com.tencent.mm.plugin.card.ui.b0) s4Var2).T != null) {
                com.tencent.mm.plugin.card.ui.q qVar = (com.tencent.mm.plugin.card.ui.q) ((com.tencent.mm.plugin.card.ui.b0) s4Var2).T;
                qVar.getClass();
                int i17 = CardDetailUI.T;
                qVar.f89746a.getClass();
            }
        }
        View view4 = g0Var.f365779h;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardShareUsersInfoHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
