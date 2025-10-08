package com.tencent.mm.plugin.remittance.ui;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148508d;

    public m1(RemittanceBaseUI remittanceBaseUI) {
        this.f148508d = remittanceBaseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        RemittanceBaseUI remittanceBaseUI = this.f148508d;
        String str = remittanceBaseUI.f147815g;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null) {
            remittanceBaseUI.f147831t.setImageResource(R.drawable.bhm);
        } else {
            remittanceBaseUI.f147831t.setImageBitmap(bitmapA);
        }
    }
}
