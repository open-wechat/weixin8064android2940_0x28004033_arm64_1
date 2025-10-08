package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class i3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89650d;

    public i3(CardNewMsgUI cardNewMsgUI) {
        this.f89650d = cardNewMsgUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        int iT;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        CardNewMsgUI cardNewMsgUI = this.f89650d;
        if (i16 != cardNewMsgUI.f89518f.getCount()) {
            gm1.k kVar = (gm1.k) cardNewMsgUI.f89518f.getItem(i16);
            if (kVar != null) {
                int i17 = kVar.field_jump_type;
                if (i17 == 3) {
                    if (!TextUtils.isEmpty(kVar.field_card_id)) {
                        cardNewMsgUI.L6(kVar.field_card_id, false);
                    } else if (TextUtils.isEmpty(kVar.field_card_tp_id)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "field_card_id and field_card_tp_id is null", null);
                    } else {
                        cardNewMsgUI.L6(kVar.field_card_tp_id, false);
                    }
                } else if (i17 == 2) {
                    if (TextUtils.isEmpty(kVar.field_url)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "field_url is null", null);
                    } else {
                        um1.d.j(cardNewMsgUI, kVar.field_url, 4);
                    }
                } else if (i17 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "field_jump_type is MM_CARD_ITEM_XML_MSG_JUMP_TYPE_NO", null);
                } else if (i17 == 4) {
                    if (!TextUtils.isEmpty(kVar.field_card_id)) {
                        cardNewMsgUI.L6(kVar.field_card_id, true);
                    } else if (TextUtils.isEmpty(kVar.field_card_tp_id)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "field_card_id and field_card_tp_id is null", null);
                    } else {
                        cardNewMsgUI.L6(kVar.field_card_tp_id, true);
                    }
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, Integer.valueOf(cardNewMsgUI.getIntent().getBooleanExtra("from_menu", false) ? 7 : 1), kVar.field_card_id, kVar.field_card_tp_id, kVar.field_msg_id, "");
            }
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (gm1.t0.Ba().x0() > 0) {
            gm1.t0.Ba().f254462d.i("CardMsgInfo", " update CardMsgInfo set read_state = 0  where read_state = 1");
            iT = 1;
        } else {
            iT = cardNewMsgUI.f89518f.t();
        }
        cardNewMsgUI.f89518f.f();
        if (!cardNewMsgUI.f89522m) {
            if (cardNewMsgUI.f89520h.getParent() != null) {
                cardNewMsgUI.f89517e.removeFooterView(cardNewMsgUI.f89520h);
            }
            s3 s3Var = cardNewMsgUI.f89518f;
            if (!(s3Var.f89780o >= s3Var.f89781p) && cardNewMsgUI.f89521i.getParent() == null && iT > 0) {
                cardNewMsgUI.f89517e.addFooterView(cardNewMsgUI.f89521i);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "add mLoadingFooterView", null);
            }
        }
        cardNewMsgUI.f89522m = true;
        View view2 = cardNewMsgUI.f89520h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
