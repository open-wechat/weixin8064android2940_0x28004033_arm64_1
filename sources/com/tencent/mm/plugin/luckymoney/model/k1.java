package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136736d;

    /* renamed from: e */
    public final /* synthetic */ l1 f136737e;

    public k1(l1 l1Var, Bitmap bitmap) {
        this.f136737e = l1Var;
        this.f136736d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f136737e;
        int iIntValue = ((Integer) l1Var.f136774g.f136794d.getTag(R.id.j19)).intValue();
        Bitmap bitmap = this.f136736d;
        if (iIntValue <= 0 || iIntValue != l1Var.f136772e) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "pss subtype: %s, %s", Integer.valueOf(iIntValue), Integer.valueOf(l1Var.f136772e));
        } else {
            l1Var.f136774g.f136794d.setImageBitmap(bitmap);
            i13.e eVar = l1Var.f136774g.f136791a;
            if (eVar != null) {
                eVar.onComplete(true);
            }
        }
        String str = (String) l1Var.f136774g.f136794d.getTag(R.id.j1c);
        if (x8.K0(l1Var.f136773f) || !l1Var.f136773f.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "pss url: %s, %s", str, l1Var.f136773f);
            return;
        }
        l1Var.f136774g.f136794d.setImageBitmap(bitmap);
        i13.e eVar2 = l1Var.f136774g.f136791a;
        if (eVar2 != null) {
            eVar2.onComplete(true);
        }
    }
}
