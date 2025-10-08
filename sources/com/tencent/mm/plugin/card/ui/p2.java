package com.tencent.mm.plugin.card.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;
import wq4.qr;
import wq4.ur;

/* loaded from: classes4.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ur f89735d;

    /* renamed from: e */
    public final /* synthetic */ CardIndexUI f89736e;

    public p2(CardIndexUI cardIndexUI, ur urVar) {
        this.f89736e = cardIndexUI;
        this.f89735d = urVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardIndexUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ur urVar = this.f89735d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "click header view: %s", Integer.valueOf(urVar.f411892g));
        int i16 = urVar.f411892g;
        if (i16 == 1) {
            um1.d.j(this.f89736e, urVar.f411893h, 0);
        } else if (i16 == 2) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            qr qrVar = urVar.f411894i;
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
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardIndexUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
