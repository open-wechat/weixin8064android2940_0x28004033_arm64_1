package com.tencent.mm.plugin.flash.action;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes13.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f128985d;

    public t0(Activity activity) {
        this.f128985d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        lq2.c.k("msgVerify", "camera or mic \u6b63\u5728\u88ab\u5360\u7528");
        lq2.c.c().f53429s = 1;
        lq2.c.h(90033);
        Intent intentT6 = FaceFlashActionUI.T6(4, 90030, "finish by voip call");
        Activity activity = this.f128985d;
        activity.setResult(1, intentT6);
        activity.finish();
    }
}
