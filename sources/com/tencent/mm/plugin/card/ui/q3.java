package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gm1.h f89756d;

    /* renamed from: e */
    public final /* synthetic */ gm1.k f89757e;

    /* renamed from: f */
    public final /* synthetic */ s3 f89758f;

    public q3(s3 s3Var, gm1.h hVar, gm1.k kVar) {
        this.f89758f = s3Var;
        this.f89756d = hVar;
        this.f89757e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        gm1.h hVar = this.f89756d;
        int i16 = hVar.f254422e;
        gm1.k kVar = this.f89757e;
        s3 s3Var = this.f89758f;
        if (i16 == 0) {
            intent.setClass(s3Var.f89782q.getContext(), CardDetailUI.class);
            intent.putExtra("key_card_id", hVar.f254420c);
            intent.putExtra("key_card_ext", hVar.f254421d);
            intent.putExtra("key_from_scene", 17);
            CardNewMsgUI cardNewMsgUI = s3Var.f89782q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(cardNewMsgUI, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cardNewMsgUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(cardNewMsgUI, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (i16 == 1) {
            intent.setClass(s3Var.f89782q.getContext(), CardConsumeSuccessUI.class);
            intent.putExtra("key_card_id", kVar.field_card_id);
            intent.putExtra("key_from_scene", 2);
            CardNewMsgUI cardNewMsgUI2 = s3Var.f89782q;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent);
            Collections.reverse(arrayList3);
            ie0.a.d(cardNewMsgUI2, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cardNewMsgUI2.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(cardNewMsgUI2, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 8, kVar.field_card_id, kVar.field_card_tp_id, kVar.field_msg_id, hVar.f254420c);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
