package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f136668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136669f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f136670g;

    public g2(h2 h2Var, Bitmap bitmap, int i16, String str) {
        this.f136670g = h2Var;
        this.f136667d = bitmap;
        this.f136668e = i16;
        this.f136669f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f136669f;
        h2 h2Var = this.f136670g;
        Bitmap bitmap = this.f136667d;
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(this.f136668e), str);
            i13.e eVar = h2Var.f136677a;
            if (eVar != null) {
                eVar.onComplete(false);
                return;
            }
            return;
        }
        String str2 = (String) h2Var.f136678b.getTag(R.id.j1c);
        if (x8.K0(str) || !str.equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "pss url: %s, %s", str2, str);
        } else {
            h2Var.f136678b.setImageBitmap(bitmap);
        }
        i13.e eVar2 = h2Var.f136677a;
        if (eVar2 != null) {
            eVar2.onComplete(true);
        }
        if (h2Var.f136678b.getId() == R.id.nni) {
            r2.aa(h2Var.f136680d, h2Var.f136678b, this.f136669f, 3, this.f136668e, h2Var.f136679c);
        }
    }
}
