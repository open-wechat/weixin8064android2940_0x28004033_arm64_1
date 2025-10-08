package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.br;
import wq4.qr;

/* loaded from: classes4.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f90013d;

    /* renamed from: e */
    public final /* synthetic */ VipCardListUI f90014e;

    public w0(c75.s0 s0Var, VipCardListUI vipCardListUI) {
        this.f90013d = s0Var;
        this.f90014e = vipCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/VipCardListUI$VipCardConverter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t0 t0Var = (t0) this.f90013d.f20435i;
        br brVarA = t0Var.a();
        int i16 = brVarA.f395866v;
        VipCardListUI vipCardListUI = this.f90014e;
        if (i16 == 1) {
            um1.d.j((MMActivity) vipCardListUI.getContext(), brVarA.f395867w, 0);
        } else if (i16 == 2) {
            qr qrVar = brVarA.f395868x;
            um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
        } else if (i16 == 3) {
            String user_card_id = t0Var.a().f395851d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            VipCardListUI.O6(vipCardListUI, user_card_id);
        } else {
            String user_card_id2 = t0Var.a().f395851d;
            kotlin.jvm.internal.o.f(user_card_id2, "user_card_id");
            VipCardListUI.O6(vipCardListUI, user_card_id2);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = 1;
        objArr[1] = Long.valueOf(System.currentTimeMillis() / 1000);
        objArr[2] = t0Var.a().f395851d;
        String user_card_id3 = t0Var.a().f395851d;
        kotlin.jvm.internal.o.f(user_card_id3, "user_card_id");
        Iterator it = vipCardListUI.f89899w.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((t0) next).a().f395851d, user_card_id3)) {
                break;
            } else {
                i17 = i18;
            }
        }
        objArr[3] = Integer.valueOf(i17);
        objArr[4] = 0;
        objArr[5] = Integer.valueOf(vipCardListUI.C);
        g0Var.c(19748, objArr);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI$VipCardConverter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
