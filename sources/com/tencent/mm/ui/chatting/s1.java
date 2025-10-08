package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public final class s1 implements u1 {
    @Override // com.tencent.mm.ui.chatting.u1
    public boolean a(String str, Context context, MMFragment mMFragment, String str2) {
        if (str.startsWith("weixin://openNativeUrl/weixinHB/startsendnormalhbrequest")) {
            Intent intent = new Intent();
            intent.putExtra("key_type", 0);
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
            return true;
        }
        if (str.startsWith("weixin://openNativeUrl/weixinHB/startsendrandomhbrequest")) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_type", 1);
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent2, null);
            return true;
        }
        if (str.startsWith("weixin://openNativeUrl/weixinHB/startsendhblistrequest")) {
            Intent intent3 = new Intent();
            intent3.putExtra("key_type", 1);
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyMyRecordUI", intent3, null);
            return true;
        }
        if (str.startsWith("weixin://openNativeUrl/weixinHB/startreceivehblistrequest")) {
            Intent intent4 = new Intent();
            intent4.putExtra("key_type", 2);
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyMyRecordUI", intent4, null);
            return true;
        }
        if (str.startsWith("weixin://openNativeUrl/weixinHB/openDetail")) {
            Intent intent5 = new Intent();
            intent5.putExtra("key_native_url", str);
            oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent5, null);
            return true;
        }
        if (!str.startsWith("weixin://openNativeUrl/weixinHB/startreceivebizhbrequest")) {
            return false;
        }
        Intent intent6 = new Intent();
        intent6.putExtra("key_way", 5);
        intent6.putExtra("key_native_url", str);
        intent6.putExtra("key_static_from_scene", 1);
        oq4.l.j(context, "luckymoney", ".ui.LuckyMoneyBusiReceiveUI", intent6, null);
        return true;
    }
}
