package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.activity.ComponentActivity;
import com.tencent.mm.R;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62620f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f62621g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f62622h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f62623i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r3 f62624m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Context context, String str, String str2, int i16, String str3, String str4, r3 r3Var) {
        super(0);
        this.f62618d = context;
        this.f62619e = str;
        this.f62620f = str2;
        this.f62621g = i16;
        this.f62622h = str3;
        this.f62623i = str4;
        this.f62624m = r3Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        boolean z16;
        ru1.h hVar = ru1.i.f349661a;
        Context context = this.f62618d;
        kotlin.jvm.internal.o.g(context, "context");
        if (hVar.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiWecoinTool", "[launchWecoinPurchase] show EmojiStoreWecoinTutorialDialog", null);
            hVar.e(true);
            hVar.b(context).A();
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            String productId = this.f62619e;
            kotlin.jvm.internal.o.g(productId, "productId");
            String priceType = this.f62620f;
            kotlin.jvm.internal.o.g(priceType, "priceType");
            String priceNum = this.f62622h;
            kotlin.jvm.internal.o.g(priceNum, "priceNum");
            String goodName = this.f62623i;
            kotlin.jvm.internal.o.g(goodName, "goodName");
            String string = context.getResources().getString(R.string.bwd);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{goodName}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Intent intent = new Intent();
            intent.putExtra("key_product_id", productId);
            intent.putExtra("key_currency_type", priceType);
            intent.putExtra("key_pay_type", 6);
            intent.putExtra("key_wecoin_price", String.valueOf(this.f62621g));
            intent.putExtra("key_price", hVar.c(priceNum));
            intent.putExtra("key_desc", str);
            intent.putExtra("key_product_title_insufficient", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.bx7));
            intent.setClassName(context, "com.tencent.mm.plugin.wallet_index.ui.WecoinIapUI");
            ((ComponentActivity) context).getActivityResultRegistry().e(productId, new e0.d(), new r2(this.f62624m, productId, goodName)).a(intent, null);
        }
        return oh5.f0.f319900a;
    }
}
