package pr3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f330369d;

    /* renamed from: e */
    public final /* synthetic */ boolean f330370e;

    /* renamed from: f */
    public final /* synthetic */ String f330371f;

    /* renamed from: g */
    public final /* synthetic */ u0 f330372g;

    public t0(String str, boolean z16, String str2, u0 u0Var) {
        this.f330369d = str;
        this.f330370e = z16;
        this.f330371f = str2;
        this.f330372g = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        q84 q84VarE;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$setThumb$1");
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f330369d, options);
        ((rd5.t0) rd5.t0.f344539d).B(new s0(this.f330372g, bitmapF));
        String str = this.f330370e ? "halfScreenVideoThumbDownload" : "halfScreenVideoThumbCache";
        or3.a.c(this.f330371f, bitmapF, options);
        or3.d.b(bitmapF != null);
        boolean z16 = bitmapF != null;
        u0 u0Var = this.f330372g;
        u0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        mt3.y yVar = u0Var.f330384e;
        or3.d.c(z16, (yVar == null || (q84VarE = yVar.e()) == null) ? null : q84VarE.f408104i, str);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$setThumb$1");
    }
}
