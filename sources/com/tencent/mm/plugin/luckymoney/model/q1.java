package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f136843e;

    public q1(r1 r1Var, Bitmap bitmap) {
        this.f136843e = r1Var;
        this.f136842d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = this.f136843e;
        int iIntValue = ((Integer) r1Var.f136854g.f136867d.getTag(R.id.j19)).intValue();
        Bitmap bitmap = this.f136842d;
        if (iIntValue <= 0 || iIntValue != r1Var.f136852e) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "subtype\uff0clocal\uff1a%s\u3001callback\uff1a%s", Integer.valueOf(iIntValue), Integer.valueOf(r1Var.f136852e));
        } else {
            r1Var.f136854g.f136867d.setImageBitmap(bitmap);
        }
        String str = (String) r1Var.f136854g.f136867d.getTag(R.id.j1c);
        if (x8.K0(r1Var.f136853f) || !r1Var.f136853f.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "url, local\uff1a%s,  callback\uff1a%s", str, r1Var.f136853f);
        } else {
            r1Var.f136854g.f136867d.setImageBitmap(bitmap);
        }
    }
}
