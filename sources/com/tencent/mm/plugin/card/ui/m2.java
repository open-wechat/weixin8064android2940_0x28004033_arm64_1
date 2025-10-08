package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;
import java.util.Collections;
import wq4.qr;
import wq4.sr;

/* loaded from: classes4.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sr f89698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageUI f89699e;

    public m2(CardHomePageUI cardHomePageUI, sr srVar) {
        this.f89699e = cardHomePageUI;
        this.f89698d = srVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardHomePageUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sr srVar = this.f89698d;
        int i16 = srVar.f410118h;
        CardHomePageUI cardHomePageUI = this.f89699e;
        if (i16 == 1) {
            um1.d.j(cardHomePageUI, srVar.f410119i, 0);
        } else if (i16 == 2) {
            if (srVar.f410120m != null) {
                StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                qr qrVar = srVar.f410120m;
                String str = qrVar.f408458d;
                jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                jxVar.f213336a = str;
                String str2 = qrVar.f408459e;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                jxVar.f213337b = str2;
                jxVar.f213339d = 1028;
                startAppBrandUIFromOuterEvent.e();
            }
        } else if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CardHomePageUI", "unknown op action: %s", Integer.valueOf(i16));
        } else if ("weixin://wccard/sharecarddetail".equals(srVar.f410121n)) {
            Intent intent = new Intent(cardHomePageUI, (Class<?>) ShareCardListUI.class);
            intent.putExtra("key_layout_buff", cardHomePageUI.D);
            CardHomePageUI cardHomePageUI2 = this.f89699e;
            cardHomePageUI2.E = true;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(cardHomePageUI2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardHomePageUI$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cardHomePageUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(cardHomePageUI2, "com/tencent/mm/plugin/card/ui/CardHomePageUI$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "ClickShareCard", 0, "", "", 0, 0, "", 0, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardHomePageUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
