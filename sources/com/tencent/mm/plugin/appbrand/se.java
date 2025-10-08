package com.tencent.mm.plugin.appbrand;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class se implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f83445d;

    public se(k6 k6Var) {
        this.f83445d = k6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        try {
            Bitmap bitmapA = qe.a(this.f83445d);
            k6 k6Var = this.f83445d;
            ThreadLocal threadLocal = com.tencent.mm.plugin.appbrand.ui.r5.f84754a;
            if (k6Var != null && bitmapA != null && !bitmapA.isRecycled()) {
                com.tencent.mm.plugin.appbrand.ui.r5.f84755b.put(k6Var, bitmapA);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeRestartHelper", "showRestartPromptForCommLibUpdated takeSnapshot appId[%s], e[%s]", this.f83445d.f70470m, e16);
        }
        this.f83445d.X0(null, "CommLibUpdated");
    }
}
