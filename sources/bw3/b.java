package bw3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import mx3.e0;

/* loaded from: classes3.dex */
public class b implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f18598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18599b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18600c;

    public b(ImageView imageView, int i16, String str) {
        this.f18598a = imageView;
        this.f18599b = i16;
        this.f18600c = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        ImageView imageView = this.f18598a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
        try {
            if (!x8.K0(str)) {
                Bitmap bitmapF = x.F(str, null);
                if (bitmapF != null) {
                    imageView.setImageBitmap(bitmapF);
                    imageView.setTag(this.f18599b, this.f18600c);
                    imageView.hashCode();
                } else {
                    m2.e("HalfScreenSubscribeUtils", "onDownloaded, bitmap==null", null);
                }
            }
        } catch (Throwable th6) {
            m2.e("HalfScreenSubscribeUtils", "onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
        int i16 = this.f18599b;
        ImageView imageView = this.f18598a;
        imageView.setTag(i16, "");
        m2.e("HalfScreenSubscribeUtils", "onDownloadError, hash=" + imageView.hashCode() + ", url=" + this.f18600c, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.adutils.HalfScreenSubscribeUtils$1");
    }
}
