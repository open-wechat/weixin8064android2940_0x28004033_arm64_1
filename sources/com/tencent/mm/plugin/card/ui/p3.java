package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89737d;

    public p3(CardNewMsgUI cardNewMsgUI) {
        this.f89737d = cardNewMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        CardNewMsgUI cardNewMsgUI = this.f89737d;
        if (id6 == R.id.dlk) {
            gm1.k kVar = (gm1.k) view.getTag();
            if (kVar == null || kVar.y0() == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(11941, 2, kVar.field_card_id, kVar.field_card_tp_id, kVar.field_msg_id, "");
            if (kVar.y0().f414545d == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "card msg action_type is MM_CARD_ITEM_XML_MSG_BUTTON_TYPE_URL", null);
                if (TextUtils.isEmpty(kVar.y0().f414547f)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "card msg button url is empty", null);
                } else {
                    um1.d.j(cardNewMsgUI, kVar.y0().f414547f, 2);
                }
            } else if (kVar.y0().f414545d == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "card msg action_type is MM_CARD_ITEM_XML_MSG_BUTTON_TYPE_SHOP", null);
                Intent intent = new Intent();
                intent.putExtra("KEY_CARD_ID", kVar.field_card_id);
                intent.putExtra("KEY_CARD_TP_ID", kVar.field_card_tp_id);
                intent.setClass(cardNewMsgUI, CardShopUI.class);
                CardNewMsgUI cardNewMsgUI2 = this.f89737d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(cardNewMsgUI2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cardNewMsgUI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(cardNewMsgUI2, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                g0Var.c(11324, "UsedStoresView", Integer.valueOf(kVar.field_card_type), kVar.field_card_tp_id, kVar.field_card_id, 0, 0, "", 0, "");
            }
        } else if (view.getId() == R.id.kjs) {
            gm1.k kVar2 = (gm1.k) view.getTag();
            if (kVar2 == null || kVar2.D0() == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (kVar2.D0().f409229d == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "card msg action_type is MM_CARD_ITEM_XML_MSG_OPERATION_REGION_TYPE_TEXT", null);
                if (TextUtils.isEmpty(kVar2.D0().f409231f)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "card msg oper region url is empty", null);
                } else {
                    um1.d.j(cardNewMsgUI, kVar2.D0().f409231f, 2);
                }
            } else if (kVar2.D0().f409229d == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardNewMsgUI", "card msg action_type is MM_CARD_ITEM_XML_MSG_OPERATION_REGION_TYPE_CARDS", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
