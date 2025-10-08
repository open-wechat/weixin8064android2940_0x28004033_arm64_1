package uw3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import com.tencent.mm.memory.r;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class a {
    public static r a(Bitmap bitmap, String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        SnsMethodCalculate.markStartTimeMs("blurBitmap", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        r rVarC = r.c(x.S(bitmap, i17));
        SnsMethodCalculate.markEndTimeMs("blurBitmap", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        if (rVarC == null) {
            m2.e("MicroMsg.BlurHelper", "returnBitmap error2 ", null);
        }
        if (rVarC != null) {
            rVarC.f64966h = false;
            new Canvas(rVarC.f64962d).drawColor(i16);
        }
        try {
            rVarC.f64966h = false;
            x.z0(rVarC.f64962d, 70, Bitmap.CompressFormat.JPEG, str, false);
        } catch (IOException e16) {
            m2.e("MicroMsg.BlurHelper", "error for exception " + e16.getMessage(), null);
            m2.n("MicroMsg.BlurHelper", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.BlurHelper", "blur done bitmap  " + rVarC, null);
        SnsMethodCalculate.markEndTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        return rVarC;
    }

    public static r b(String str, String str2) {
        r rVarA;
        SnsMethodCalculate.markStartTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        int iArgb = Color.argb(51, 255, 255, 255);
        SnsMethodCalculate.markStartTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        r rVarP = x0.p(str);
        if (rVarP == null) {
            rVarA = null;
            m2.e("MicroMsg.BlurHelper", "returnBitmap error1 ", null);
            SnsMethodCalculate.markEndTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        } else {
            rVarP.f64966h = false;
            rVarA = a(rVarP.f64962d, str2, iArgb, 55);
            SnsMethodCalculate.markEndTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        }
        SnsMethodCalculate.markEndTimeMs("blurPath", "com.tencent.mm.plugin.sns.lucky.model.BlurHelper");
        return rVarA;
    }
}
