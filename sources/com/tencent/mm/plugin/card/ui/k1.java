package com.tencent.mm.plugin.card.ui;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f89666d;

    /* renamed from: e */
    public final /* synthetic */ String f89667e;

    /* renamed from: f */
    public final /* synthetic */ l1 f89668f;

    public k1(l1 l1Var, String str, String str2) {
        this.f89668f = l1Var;
        this.f89666d = str;
        this.f89667e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f89668f;
        if (l1Var.f89685d.f89456p0.getVisibility() != 8) {
            l1Var.f89685d.f89456p0.setVisibility(8);
        }
        String str = this.f89666d;
        if (x8.K0(str) || x8.K0(l1Var.f89685d.f89449g.f89283m) || !str.equals(l1Var.f89685d.f89449g.f89283m)) {
            l1Var.f89685d.N.setVisibility(8);
        } else {
            l1Var.f89685d.N.setVisibility(0);
        }
        Bitmap bitmapDa = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da(this.f89667e);
        if (bitmapDa == null) {
            l1Var.f89685d.P.setImageResource(R.raw.download_image_icon);
        } else {
            l1Var.f89685d.P.setImageBitmap(bitmapDa);
        }
    }
}
