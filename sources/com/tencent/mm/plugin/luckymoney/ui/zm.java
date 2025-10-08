package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import wq4.em3;

/* loaded from: classes10.dex */
public class zm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f139115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f139116e;

    public zm(hn hnVar, em emVar) {
        this.f139116e = hnVar;
        this.f139115d = emVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hn hnVar = this.f139116e;
        Intent intent = new Intent(hnVar.M.getContext(), (Class<?>) LuckyMoneyPickEnvelopeItemDetailUINew.class);
        int layoutPosition = hnVar.getLayoutPosition();
        LuckyMoneyPickEnvelopeUI.M6(hnVar.M, layoutPosition);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "click normalVh thumb item , realPos : %s \uff0c mSelectPos\uff1a%s", Integer.valueOf(layoutPosition), Integer.valueOf(hnVar.M.f137876w));
        intent.putExtra("key_source_click_thumb_detail_need_close_dynamic", hnVar.M.f137858f);
        intent.putExtra("key_source_click_thumb_detail_need_close_atmosphere_dynamic", hnVar.M.f137859g);
        intent.putExtra("key_source_click_thumb_detail_resp", false);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_CLICK_THUNB_ITEM_SNAPSHOT_STRING_SYNC;
        r2VarD.x(y2Var, "");
        em emVar = this.f139115d;
        em3 em3Var = emVar.f138238b;
        if (em3Var != null) {
            try {
                rg0.j1.u().d().x(y2Var, new String(em3Var.toByteArray(), wm5.a.f393986a));
                intent.putExtra("key_source_click_thumb_detail_resp", true);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "itemView parse error: %s", e16.toString());
            }
            intent.putExtra("key_source_is_illegal", hnVar.M.W6(emVar.f138238b.f398298f));
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = hnVar.M;
            int i16 = luckyMoneyPickEnvelopeUI.f137876w;
            if (i16 >= 0 && i16 < ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).size()) {
                intent.putExtra("key_source_select_pos", hnVar.M.f137876w);
            }
            intent.putExtra("key_source_is_select_create_Envelope", hnVar.M.Y6());
            intent.putExtra("key_source_is_select_biz_Envelope", hnVar.M.X6());
        }
        intent.putExtra("key_source_original_pos", hnVar.M.f137877x);
        intent.putExtra("key_source_original_coverid", hnVar.M.L);
        intent.putExtra("key_source_sessionid", hnVar.M.K);
        intent.putExtra("key_source_cover_count", hnVar.M.f137865o.getItemCount() - 1);
        hnVar.M.startActivityForResult(intent, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
