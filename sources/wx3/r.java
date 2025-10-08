package wx3;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r extends AsyncTask {

    /* renamed from: a */
    public final String f418024a;

    /* renamed from: b */
    public String f418025b = "";

    /* renamed from: c */
    public final int f418026c;

    /* renamed from: d */
    public final int f418027d;

    /* renamed from: e */
    public final String f418028e;

    /* renamed from: f */
    public final /* synthetic */ v f418029f;

    public r(v vVar, String str, int i16, int i17, String str2) {
        this.f418029f = vVar;
        this.f418024a = str;
        this.f418026c = i16;
        this.f418027d = i17;
        this.f418028e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x015c  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r17) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wx3.r.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$ImageDecodeTask");
        Bitmap bitmap = (Bitmap) obj;
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$ImageDecodeTask");
        u uVar = this.f418029f.f418037a;
        if (uVar != null) {
            uVar.a(bitmap != null, this.f418025b, bitmap, this.f418024a);
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$ImageDecodeTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$ImageDecodeTask");
    }
}
