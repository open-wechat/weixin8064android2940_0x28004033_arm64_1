package nr3;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f313577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx3.u f313578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f313579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f313580g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f313581h;

    public c4(String str, nx3.u uVar, Context context, Button button, int i16) {
        this.f313577d = str;
        this.f313578e = uVar;
        this.f313579f = context;
        this.f313580g = button;
        this.f313581h = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4");
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f313577d, null);
        if (bitmapF == null) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", "onDownloaded, bitmap == null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4");
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new b4(this, bitmapF));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$4");
        }
    }
}
