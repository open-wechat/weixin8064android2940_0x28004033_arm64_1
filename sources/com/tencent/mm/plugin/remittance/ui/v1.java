package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import java.util.ArrayList;
import wq4.io;

/* loaded from: classes8.dex */
public class v1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ io f148674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBusiResultUI f148675e;

    public v1(RemittanceBusiResultUI remittanceBusiResultUI, io ioVar) {
        this.f148675e = remittanceBusiResultUI;
        this.f148674d = ioVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        io ioVar = this.f148674d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "app type: %s", Integer.valueOf(ioVar.f401758d));
        int i16 = ioVar.f401758d;
        RemittanceBusiResultUI remittanceBusiResultUI = this.f148675e;
        if (i16 == 1) {
            remittanceBusiResultUI.K = true;
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = ioVar.f401764m;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            String str2 = ioVar.f401765n;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            jxVar.f213337b = str2;
            jxVar.f213339d = 1034;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
        } else if (i16 == 2) {
            remittanceBusiResultUI.K = true;
            com.tencent.mm.wallet_core.ui.r1.Y(remittanceBusiResultUI.getContext(), ioVar.f401763i, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
