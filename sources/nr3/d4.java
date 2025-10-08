package nr3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class d4 {
    public static void a(Context context, Button button, float f16, nx3.u uVar) {
        SnsMethodCalculate.markStartTimeMs("adjustFloatBarIconBtn", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        if (button == null || uVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "adjustFloatBarIconBtn, but btn or btnInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("adjustFloatBarIconBtn", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        float fB = uVar.f315228p0;
        if (fB <= 0.0f) {
            fB = is4.a.b(context, 20);
        }
        float fB2 = fB + is4.a.b(context, 4) + button.getPaint().measureText(button.getText().toString());
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "btn width = " + f16, null);
        int i16 = ((int) (f16 - fB2)) / 2;
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("adjustFloatBarIconBtn", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "horizontalPadding = " + i16, null);
        button.setPadding(i16, 0, i16, 0);
        SnsMethodCalculate.markEndTimeMs("adjustFloatBarIconBtn", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
    }

    public static boolean b(Context context, nx3.u uVar, Button button) {
        SnsMethodCalculate.markStartTimeMs("checkCanUpdateIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        if (context == null || uVar == null || button == null) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "context or btnInfo or btn is null ", null);
            SnsMethodCalculate.markEndTimeMs("checkCanUpdateIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return false;
        }
        if (x8.K0(uVar.Z)) {
            SnsMethodCalculate.markEndTimeMs("checkCanUpdateIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return false;
        }
        if (!x8.J0(button.getText())) {
            SnsMethodCalculate.markEndTimeMs("checkCanUpdateIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "btnText is null ", null);
        SnsMethodCalculate.markEndTimeMs("checkCanUpdateIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        return false;
    }

    public static void c(Context context, nx3.u uVar, Button button, String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
        if (bitmapF == null) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "onDownloaded, bitmap == null", null);
            SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapF);
        float fB = uVar.f315228p0;
        if (fB <= 0.0f) {
            fB = is4.a.b(context, 20);
        }
        int iB = is4.a.b(context, 4);
        float fMeasureText = iB + fB + button.getPaint().measureText(button.getText().toString());
        float width = button.getWidth();
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "btn width = " + width, null);
        int i16 = ((int) (width - fMeasureText)) / 2;
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "horizontalPadding = " + i16, null);
        button.setPadding(i16, 0, i16, 0);
        button.setIncludeFontPadding(false);
        y3.b.g(bitmapDrawable, Color.parseColor(uVar.I));
        int i17 = (int) fB;
        bitmapDrawable.setBounds(0, 0, i17, i17);
        button.setCompoundDrawables(bitmapDrawable, null, null, null);
        button.setCompoundDrawablePadding(iB);
        SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
    }

    public static void d(Context context, nx3.u uVar, Button button, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        ((rd5.t0) rd5.t0.f344539d).g(new c4(str, uVar, context, button, i16));
        SnsMethodCalculate.markEndTimeMs("setBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
    }

    public static void e(Context context, nx3.u uVar, Button button) {
        SnsMethodCalculate.markStartTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        try {
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", th6.toString(), null);
        }
        if (!b(context, uVar, button)) {
            SnsMethodCalculate.markEndTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        if (button.getWidth() <= 0) {
            button.addOnLayoutChangeListener(new y3(context, uVar, button));
            SnsMethodCalculate.markEndTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "already onLayoutChange, then updateBtnIconLogic", null);
            f(context, uVar, button);
            SnsMethodCalculate.markEndTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        }
    }

    public static void f(Context context, nx3.u uVar, Button button) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        String strL = mx3.t0.l("adId", uVar.Z);
        if (!x8.K0(strL) && w6.k(strL)) {
            com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "icon exists, url = " + uVar.Z, null);
            c(context, uVar, button, strL);
            SnsMethodCalculate.markEndTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        String str = uVar.Z;
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        } else {
            button.hashCode();
            button.setTag(R.id.n1z, str);
            mx3.t0.b("adId", str, false, 41, 0, new z3(button, str, context, uVar));
            SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        }
        SnsMethodCalculate.markEndTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
    }
}
