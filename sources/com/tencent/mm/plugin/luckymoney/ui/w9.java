package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class w9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x9 f138982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138983e;

    public w9(x9 x9Var, String str) {
        this.f138982d = x9Var;
        this.f138983e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUINewYearUIC$renderSendButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x9 x9Var = this.f138982d;
        x9Var.getClass();
        String str = this.f138983e;
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("key_session_id", UUID.randomUUID().toString());
            intent.putExtra("key_username", str);
            intent.putExtra("key_chatroom_num", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str));
            intent.putExtra("key_way", 1);
            intent.putExtra("key_type", 1);
            intent.putExtra("key_from", 1);
            intent.putExtra("pay_channel", 14);
            oq4.l.j(x9Var.getContext(), "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
        }
        i13.j.f266223a.a(9);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUINewYearUIC$renderSendButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
