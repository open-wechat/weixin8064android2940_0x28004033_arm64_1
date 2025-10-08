package nr3;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f313556d;

    /* renamed from: e */
    public final /* synthetic */ c4 f313557e;

    public b4(c4 c4Var, Bitmap bitmap) {
        this.f313557e = c4Var;
        this.f313556d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4$1");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f313556d);
        c4 c4Var = this.f313557e;
        float fB = c4Var.f313578e.f315228p0;
        if (fB <= 0.0f) {
            fB = is4.a.b(c4Var.f313579f, 20);
        }
        int iB = is4.a.b(c4Var.f313579f, 4);
        float fMeasureText = iB + fB + c4Var.f313580g.getPaint().measureText(c4Var.f313580g.getText().toString());
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "btn width = " + c4Var.f313581h, null);
        int i16 = ((int) (((float) c4Var.f313581h) - fMeasureText)) / 2;
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4$1");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "horizontalPadding = " + i16, null);
        c4Var.f313580g.setPadding(i16, 0, i16, 0);
        c4Var.f313580g.setIncludeFontPadding(false);
        y3.b.g(bitmapDrawable, Color.parseColor(c4Var.f313578e.I));
        int i17 = (int) fB;
        bitmapDrawable.setBounds(0, 0, i17, i17);
        c4Var.f313580g.setCompoundDrawables(bitmapDrawable, null, null, null);
        c4Var.f313580g.setCompoundDrawablePadding(iB);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4$1");
    }
}
