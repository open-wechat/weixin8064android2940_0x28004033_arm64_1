package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.RemittanceRefuseEvent;
import com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI;
import dl.tq;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class y3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceRefuseEvent f148718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI.AnonymousClass2 f148719e;

    public y3(RemittanceDetailUI.AnonymousClass2 anonymousClass2, RemittanceRefuseEvent remittanceRefuseEvent) {
        this.f148719e = anonymousClass2;
        this.f148718d = remittanceRefuseEvent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Map map;
        RemittanceDetailUI.AnonymousClass2 anonymousClass2 = this.f148719e;
        RemittanceDetailUI remittanceDetailUI = RemittanceDetailUI.this;
        boolean z16 = remittanceDetailUI.f148072z1;
        RemittanceRefuseEvent remittanceRefuseEvent = this.f148718d;
        if (z16) {
            tq tqVar = remittanceRefuseEvent.f52024g;
            RemittanceDetailUI.this.doSceneProgress(new com.tencent.mm.plugin.remittance.model.k1(tqVar.f214175a, tqVar.f214176b, RemittanceDetailUI.this.f148062v1, 2, "", ""));
            return;
        }
        f3 f3Var = remittanceDetailUI.T1;
        if (f3Var != null) {
            f3Var.getClass();
            map = f3.f148393s;
        } else {
            map = null;
        }
        Map map2 = map;
        RemittanceDetailUI remittanceDetailUI2 = RemittanceDetailUI.this;
        Long l16 = (Long) ((HashMap) remittanceDetailUI2.O1).get(Integer.valueOf(remittanceDetailUI2.N1));
        if (l16 == null) {
            l16 = 0L;
        }
        tq tqVar2 = remittanceRefuseEvent.f52024g;
        String str = tqVar2.f214175a;
        String str2 = tqVar2.f214176b;
        int i17 = tqVar2.f214177c;
        String str3 = tqVar2.f214178d;
        tqVar2.getClass();
        RemittanceDetailUI remittanceDetailUI3 = RemittanceDetailUI.this;
        com.tencent.mm.plugin.remittance.model.n0 n0Var = new com.tencent.mm.plugin.remittance.model.n0(str, str2, i17, "refuse", str3, 0, remittanceDetailUI3.f148062v1, remittanceDetailUI3.N1, map2, l16.longValue(), RemittanceDetailUI.this.f148058t1);
        n0Var.setProcessName("RemittanceProcess");
        RemittanceDetailUI.this.doSceneProgress(n0Var);
    }
}
