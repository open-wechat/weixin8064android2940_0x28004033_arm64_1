package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f138098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138099e;

    public b4(c4 c4Var, String str) {
        this.f138098d = c4Var;
        this.f138099e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUINewYearUIC$renderSendButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c4 c4Var = this.f138098d;
        c4Var.getClass();
        String str = this.f138099e;
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("key_session_id", UUID.randomUUID().toString());
            intent.putExtra("key_username", str);
            intent.putExtra("key_chatroom_num", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str));
            intent.putExtra("key_way", 1);
            intent.putExtra("key_type", 1);
            intent.putExtra("key_from", 1);
            intent.putExtra("pay_channel", 14);
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
            oq4.l.j(c4Var.getContext(), "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
        }
        i13.j.f266223a.a(9);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUINewYearUIC$renderSendButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
