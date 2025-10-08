package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f136558d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f136559e;

    /* renamed from: f */
    public final /* synthetic */ e2 f136560f;

    public d2(e2 e2Var, String str, Bitmap bitmap) {
        this.f136560f = e2Var;
        this.f136558d = str;
        this.f136559e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = this.f136560f;
        String str = (String) e2Var.f136579a.getTag(R.id.j1c);
        String str2 = this.f136558d;
        if (x8.K0(str2) || !str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "pss url: %s, %s", str, str2);
        } else {
            e2Var.f136579a.setImageBitmap(this.f136559e);
        }
    }
}
