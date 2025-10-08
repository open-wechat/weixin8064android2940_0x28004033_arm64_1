package com.tencent.mm.plugin.card.ui.v3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.jr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jr f89998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89999e;

    public u(jr jrVar, CardHomePageV3UI cardHomePageV3UI) {
        this.f89998d = jrVar;
        this.f89999e = cardHomePageV3UI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$updateHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jr jrVar = this.f89998d;
        int i16 = jrVar.f402640g;
        CardHomePageV3UI cardHomePageV3UI = this.f89999e;
        if (i16 == 1) {
            um1.d.j((MMActivity) cardHomePageV3UI.getContext(), jrVar.f402641h, 0);
        } else if (i16 == 2) {
            qr qrVar = jrVar.f402642i;
            if (qrVar != null) {
                um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                cardHomePageV3UI.f89868u = true;
            }
        } else if (i16 != 3) {
            m2.s(cardHomePageV3UI.f89855e, "unknown type " + jrVar.f402640g, null);
        } else if ("weixin://mktcard/cert".equals(jrVar.f402643m)) {
            m2.j(cardHomePageV3UI.f89855e, "go to cert list", null);
            cardHomePageV3UI.startActivityForResult(new Intent(cardHomePageV3UI.getContext(), (Class<?>) CardTicketListUI.class), 2);
        } else if ("weixin://mktcard/membercard".equals(jrVar.f402643m)) {
            m2.j(cardHomePageV3UI.f89855e, "go to vip card list", null);
            cardHomePageV3UI.startActivityForResult(new Intent(cardHomePageV3UI.getContext(), (Class<?>) VipCardListUI.class), 1);
        } else if ("weixin://mktcard/coupon".equals(jrVar.f402643m)) {
            String str = jrVar.f402638e;
            m2.j(cardHomePageV3UI.f89855e, "go to vip card list", null);
            Intent intent = new Intent(cardHomePageV3UI.getContext(), (Class<?>) CouponCardListUI.class);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str);
            cardHomePageV3UI.startActivityForResult(intent, 3);
        } else if ("weixin://mktcard/couponv2".equals(jrVar.f402643m)) {
            String str2 = jrVar.f402638e;
            m2.j(cardHomePageV3UI.f89855e, "go to coupon gift card list", null);
            Intent intent2 = new Intent(cardHomePageV3UI.getContext(), (Class<?>) CouponAndGiftCardListV4UI.class);
            intent2.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
            cardHomePageV3UI.startActivityForResult(intent2, 5);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19673, jrVar.f402638e, Long.valueOf(System.currentTimeMillis() / 1000));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$updateHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
