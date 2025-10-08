package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f136676e;

    public h1(i1 i1Var, Bitmap bitmap) {
        this.f136676e = i1Var;
        this.f136675d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        i1 i1Var = this.f136676e;
        int iIntValue = ((Integer) i1Var.f136694g.f136717e.getTag(R.id.j19)).intValue();
        Bitmap bitmap = this.f136675d;
        if (iIntValue <= 0 || iIntValue != i1Var.f136692e) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "subtype\uff0clocal\uff1a%s\u3001callback\uff1a%s", Integer.valueOf(iIntValue), Integer.valueOf(i1Var.f136692e));
        } else {
            i1Var.f136694g.f136717e.setImageBitmap(bitmap);
            i13.e eVar = i1Var.f136694g.f136713a;
            if (eVar != null) {
                eVar.onComplete(true);
            }
            j1 j1Var = i1Var.f136694g;
            r2.aa(j1Var.f136719g, j1Var.f136717e, i1Var.f136693f, 2, i1Var.f136692e, j1Var.f136718f);
        }
        String str = (String) i1Var.f136694g.f136717e.getTag(R.id.j1c);
        if (x8.K0(i1Var.f136693f) || !i1Var.f136693f.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "url, local\uff1a%s,  callback\uff1a%s", str, i1Var.f136693f);
            return;
        }
        i1Var.f136694g.f136717e.setImageBitmap(bitmap);
        i13.e eVar2 = i1Var.f136694g.f136713a;
        if (eVar2 != null) {
            eVar2.onComplete(true);
        }
        j1 j1Var2 = i1Var.f136694g;
        r2.aa(j1Var2.f136719g, j1Var2.f136717e, i1Var.f136693f, 2, i1Var.f136692e, j1Var2.f136718f);
    }
}
