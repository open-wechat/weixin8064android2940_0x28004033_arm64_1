package k04;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.sns.model.f2;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import pw3.x0;

/* loaded from: classes4.dex */
public class f extends f2 {

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f285449c;

    /* renamed from: d, reason: collision with root package name */
    public final String f285450d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f285451e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f285452f;

    public f(h hVar, ImageView imageView, String str) {
        this.f285452f = hVar;
        this.f285449c = imageView;
        this.f285450d = str;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public Object a(Object[] objArr) {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        int i16 = h.f285461t;
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        boolean z16 = this.f285452f.f285466p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (z16) {
            bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        } else {
            int iRa = l4.Ra();
            int iRa2 = l4.Ra();
            this.f285451e = com.tencent.mm.sdk.platformtools.x.O(this.f285450d, iRa, iRa2, true);
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(this.f285451e, Exif.fromFile(r4).getOrientationInDegree());
            this.f285451e = bitmapS0;
            this.f285451e = h2.e0(bitmapS0);
            bool = Boolean.TRUE;
            SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        }
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        return bool;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        ExecutorService executorServicePa = l4.Pa();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        return executorServicePa;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        super.c((Boolean) obj);
        int i16 = h.f285461t;
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        h hVar = this.f285452f;
        boolean z16 = hVar.f285466p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (!z16 && x0.f(this.f285451e)) {
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            HashMap map = hVar.f285462i;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            Bitmap bitmap = this.f285451e;
            String str = this.f285450d;
            map.put(str, bitmap);
            ImageView imageView = this.f285449c;
            if (imageView.getTag() != null && (imageView.getTag() instanceof String) && imageView.getTag().equals(str)) {
                imageView.setImageBitmap(this.f285451e);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter$ThumbLoader");
    }
}
