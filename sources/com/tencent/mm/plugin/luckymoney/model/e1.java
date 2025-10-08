package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f136577d;

    /* renamed from: e */
    public final /* synthetic */ f1 f136578e;

    public e1(f1 f1Var, Bitmap bitmap) {
        this.f136578e = f1Var;
        this.f136577d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f136578e;
        ImageView imageView = f1Var.f136607f.f136666d;
        if (imageView != null) {
            String str = (String) imageView.getTag(R.id.j1c);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[loadThumbView] loadUrl: %s, oldUrl:%s", f1Var.f136606e, str);
            if (x8.K0(f1Var.f136606e) || !f1Var.f136606e.equals(str)) {
                i13.e eVar = f1Var.f136607f.f136663a;
                if (eVar != null) {
                    eVar.onComplete(false);
                    return;
                }
                return;
            }
            f1Var.f136607f.f136666d.setImageBitmap(this.f136577d);
            i13.e eVar2 = f1Var.f136607f.f136663a;
            if (eVar2 != null) {
                eVar2.onComplete(true);
            }
        }
    }
}
