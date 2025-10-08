package com.tencent.mm.plugin.flash;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes13.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f129053d;

    public s(Activity activity) {
        this.f129053d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        lq2.c.k("msgVerify", "camera or mic \u6b63\u5728\u88ab\u5360\u7528");
        lq2.c.b().B = 1;
        lq2.c.f(90033);
        Intent intentS6 = FaceFlashUI.S6(4, 90033, "finish by voip call");
        Activity activity = this.f129053d;
        activity.setResult(1, intentS6);
        activity.finish();
    }
}
