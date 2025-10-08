package wx3;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mx3.t0;

/* loaded from: classes4.dex */
public class t extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f418033a;

    /* renamed from: b, reason: collision with root package name */
    public final String f418034b;

    /* renamed from: c, reason: collision with root package name */
    public final String f418035c;

    /* renamed from: d, reason: collision with root package name */
    public final u f418036d;

    public t(String str, String str2, String str3, u uVar) {
        this.f418034b = str;
        this.f418035c = str2;
        this.f418033a = str3;
        this.f418036d = uVar;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        String str = this.f418035c;
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        Bitmap bitmapB = v.b(this.f418034b, this.f418033a);
        if (bitmapB != null) {
            m2.j("SphereImageView.SphereImageLoader", "has shot", null);
        } else {
            try {
                if (TextUtils.isEmpty(str)) {
                    m2.e("SphereImageView.SphereImageLoader", "thumbUrl is empty", null);
                } else {
                    bitmapB = t0.h(str);
                    if (bitmapB != null) {
                        m2.j("SphereImageView.SphereImageLoader", "has cache thumb", null);
                    }
                }
            } catch (Throwable th6) {
                m2.e("SphereImageView.SphereImageLoader", "getCachedImg exp:" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        return bitmapB;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        Bitmap bitmap = (Bitmap) obj;
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        u uVar = this.f418036d;
        if (uVar != null) {
            uVar.a(true, "", bitmap, this.f418034b);
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$MaskImageDecodeTask");
    }
}
