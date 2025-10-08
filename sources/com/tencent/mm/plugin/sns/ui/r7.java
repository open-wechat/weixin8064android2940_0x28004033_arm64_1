package com.tencent.mm.plugin.sns.ui;

import android.graphics.BitmapFactory;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class r7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f160446d;

    public r7(o7 o7Var) {
        this.f160446d = o7Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.PicWidget$3");
        System.currentTimeMillis();
        o7 o7Var = this.f160446d;
        ArrayList<String> arrayListD = o7Var.f160086g.d();
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.PicWidget");
        o7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("reportPhotoInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
        for (String str : arrayListD) {
            Exif exifFromFile = Exif.fromFile(str);
            int i16 = (exifFromFile.latitude < 0.0d || exifFromFile.longitude < 0.0d) ? 0 : 1;
            String str2 = exifFromFile.model;
            int i17 = exifFromFile.imageWidth;
            int i18 = exifFromFile.imageHeight;
            if (i17 <= 0 || i18 <= 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                com.tencent.mm.sdk.platformtools.x.F(str, options);
                int i19 = options.outWidth;
                i18 = options.outHeight;
                i17 = i19;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15523, Integer.valueOf(i16), str2, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf((int) exifFromFile.getUxtimeDatatimeOriginal()));
        }
        SnsMethodCalculate.markEndTimeMs("reportPhotoInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.PicWidget");
        System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.PicWidget$3");
    }
}
