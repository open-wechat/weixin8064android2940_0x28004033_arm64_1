package ru1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes9.dex */
public abstract class i {

    /* renamed from: a */
    public static final h f349661a = new h(null);

    /* renamed from: b */
    public static int f349662b = -1;

    public static final void a(Context context, String productId, String priceType, int i16, String priceNum, String goodName) {
        h hVar = f349661a;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(productId, "productId");
        kotlin.jvm.internal.o.g(priceType, "priceType");
        kotlin.jvm.internal.o.g(priceNum, "priceNum");
        kotlin.jvm.internal.o.g(goodName, "goodName");
        if (hVar.a()) {
            m2.j("MicroMsg.EmojiWecoinTool", "[launchWecoinPurchase] show EmojiStoreWecoinTutorialDialog", null);
            hVar.b(context).A();
            return;
        }
        String string = context.getResources().getString(R.string.bwd);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{goodName}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("key_product_id", productId);
        intent.putExtra("key_currency_type", priceType);
        intent.putExtra("key_pay_type", 6);
        intent.putExtra("key_wecoin_price", String.valueOf(i16));
        intent.putExtra("key_price", hVar.c(priceNum));
        intent.putExtra("key_desc", str);
        intent.putExtra("key_product_title_insufficient", a3.f181960a.getString(R.string.bx7));
        m2.j("MicroMsg.EmojiWecoinTool", "[launchWecoinPurchase] enter wecoin pay", null);
        oq4.l.n(context, "wallet_index", ".ui.WecoinIapUI", intent, 2001);
    }
}
