package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public class z2 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f161768a;

    public z2(Bitmap bitmap) {
        this.f161768a = bitmap;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public void a(OutputStream outputStream) throws IOException {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$4");
        try {
            try {
                this.f161768a.compress(Bitmap.CompressFormat.PNG, 80, outputStream);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FlipView", e16, "", new Object[0]);
            }
        } finally {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.FlipView$4");
        }
    }
}
