package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public final class r2 extends com.tencent.mm.plugin.sns.model.f2 {

    /* renamed from: c */
    public final ImageView f160426c;

    /* renamed from: d */
    public final String f160427d;

    /* renamed from: e */
    public Bitmap f160428e;

    public r2(ImageView iv5, String path) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(path, "path");
        this.f160426c = iv5;
        this.f160427d = path;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public Object a(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        String[] params = (String[]) objArr;
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        kotlin.jvm.internal.o.g(params, "params");
        int iRa = com.tencent.mm.plugin.sns.model.l4.Ra();
        int iRa2 = com.tencent.mm.plugin.sns.model.l4.Ra();
        this.f160428e = com.tencent.mm.sdk.platformtools.x.O(this.f160427d, iRa, iRa2, true);
        this.f160428e = com.tencent.mm.sdk.platformtools.x.s0(this.f160428e, Exif.fromFile(r3).getOrientationInDegree());
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        return bool;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        ExecutorService executorServicePa = com.tencent.mm.plugin.sns.model.l4.Pa();
        kotlin.jvm.internal.o.f(executorServicePa, "getMediaExecutor(...)");
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        return executorServicePa;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        super.c(Boolean.valueOf(zBooleanValue));
        if (pw3.x0.f(this.f160428e)) {
            this.f160426c.setImageBitmap(this.f160428e);
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.FinderPicWidget$ThumbLoader");
    }
}
