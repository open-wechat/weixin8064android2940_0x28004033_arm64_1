package cx3;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Locale;
import wk5.i0;
import wq4.j84;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f206692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f206693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206694f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f206695g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f206696h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f206697i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f206698m;

    public d(String str, String str2, int i16, String str3, String str4, e eVar, int i17) {
        this.f206692d = str;
        this.f206693e = str2;
        this.f206694f = i16;
        this.f206695g = str3;
        this.f206696h = str4;
        this.f206697i = eVar;
        this.f206698m = i17;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String lowerCase;
        int iQueryQuality;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onPostScene$1");
        StringBuilder sb6 = new StringBuilder("upload ok ");
        String str = this.f206692d;
        sb6.append(str);
        sb6.append("  ");
        String str2 = this.f206693e;
        sb6.append(str2);
        sb6.append("  ");
        int i16 = this.f206694f;
        sb6.append(i16);
        sb6.append(" thumbUrl: ");
        String str3 = this.f206695g;
        sb6.append(str3);
        sb6.append(" md5: ");
        String str4 = this.f206696h;
        sb6.append(str4);
        sb6.append(" thread: ");
        sb6.append(Thread.currentThread().getName());
        m2.j("MicroMsg.SnsLivePhotoImgUpload", sb6.toString(), null);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        e eVar = this.f206697i;
        x.F(e.L(eVar), options);
        String str5 = options.outMimeType;
        if (str5 != null) {
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale, "getDefault(...)");
            lowerCase = str5.toLowerCase(locale);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        if ((!i0.l(lowerCase, "jpg", false) && !i0.l(lowerCase, "jpeg", false)) || (iQueryQuality = MMNativeJpeg.queryQuality(e.L(eVar))) == 0) {
            iQueryQuality = -1;
        }
        com.tencent.mm.plugin.sns.statistics.s.e(e.L(eVar), this.f206692d, options.outMimeType, options.outWidth, options.outHeight, iQueryQuality, w6.l(e.L(eVar)));
        e.M(eVar).k(str2);
        j84 j84Var = new j84();
        j84Var.f402166e = i16;
        j84Var.f402165d = str;
        e.N(eVar).f410556g = j84Var;
        e.N(eVar).f410560n = 0;
        e.N(eVar).f410569w = str4;
        if (!x8.K0(str3)) {
            j84 j84Var2 = new j84();
            j84Var2.f402166e = this.f206698m;
            j84Var2.f402165d = str3;
            e.N(eVar).f410558i.add(j84Var2);
        }
        try {
            e.M(eVar).m(e.N(eVar).toByteArray());
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsLivePhotoImgUpload", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markStartTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        SnsMethodCalculate.markEndTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        ((i) eVar.f206701f).a(true, false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onPostScene$1");
    }
}
