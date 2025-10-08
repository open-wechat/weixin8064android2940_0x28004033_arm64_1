package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;

/* loaded from: classes10.dex */
public final class mc extends gi3.d {

    /* renamed from: d */
    public final /* synthetic */ pc f121823d;

    public mc(pc pcVar) {
        this.f121823d = pcVar;
    }

    @Override // gi3.c
    public boolean F0(Context context, Bundle extData, gi3.b finishController) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extData, "extData");
        kotlin.jvm.internal.o.g(finishController, "finishController");
        return false;
    }

    @Override // gi3.c
    public void h3(Context context, CaptureDataManager$CaptureVideoNormalModel model, Bundle extData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(extData, "extData");
        String str = model.f146448f;
        if (str == null) {
            str = "";
        }
        this.f121823d.c(str);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.setResult(-1);
            activity.finish();
        }
    }
}
