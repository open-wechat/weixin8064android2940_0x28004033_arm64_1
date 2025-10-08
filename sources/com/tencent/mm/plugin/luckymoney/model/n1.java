package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f136803e;

    public n1(o1 o1Var, Bitmap bitmap) {
        this.f136803e = o1Var;
        this.f136802d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        o1 o1Var = this.f136803e;
        int iIntValue = ((Integer) o1Var.f136819g.f136829d.getTag(R.id.j19)).intValue();
        Bitmap bitmap = this.f136802d;
        if (iIntValue <= 0 || iIntValue != o1Var.f136817e) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "subtype\uff0clocal\uff1a%s\u3001callback\uff1a%s", Integer.valueOf(iIntValue), Integer.valueOf(o1Var.f136817e));
        } else {
            o1Var.f136819g.f136829d.setImageBitmap(bitmap);
            p1 p1Var = o1Var.f136819g;
            r2.aa(p1Var.f136832g, p1Var.f136829d, o1Var.f136818f, 1, o1Var.f136817e, p1Var.f136830e);
        }
        String str = (String) o1Var.f136819g.f136829d.getTag(R.id.j1c);
        if (x8.K0(o1Var.f136818f) || !o1Var.f136818f.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "url, local\uff1a%s,  callback\uff1a%s", str, o1Var.f136818f);
            return;
        }
        o1Var.f136819g.f136829d.setImageBitmap(bitmap);
        p1 p1Var2 = o1Var.f136819g;
        r2.aa(p1Var2.f136832g, p1Var2.f136829d, o1Var.f136818f, 1, o1Var.f136817e, p1Var2.f136830e);
    }
}
