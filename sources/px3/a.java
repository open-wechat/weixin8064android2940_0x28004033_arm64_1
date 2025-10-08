package px3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ox3.c;

/* loaded from: classes4.dex */
public class a extends View {

    /* renamed from: d, reason: collision with root package name */
    public final c f331792d;

    public a(Context context, c cVar) {
        super(context);
        this.f331792d = cVar;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarCover");
        super.onDraw(canvas);
        int height = getHeight();
        int iMin = (int) ((Math.min(height, r3) / 2.0f) * 0.8d);
        int width = (int) (getWidth() / 2.0f);
        int i16 = (int) (height / 2.0f);
        c cVar = this.f331792d;
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getBorderImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        Bitmap bitmap = cVar.f323071m;
        SnsMethodCalculate.markEndTimeMs("getBorderImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
        if (bitmap != null) {
            SnsMethodCalculate.markStartTimeMs("getBorderImgWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
            float f16 = cVar.f323072n;
            SnsMethodCalculate.markEndTimeMs("getBorderImgWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.GridLayerStyle");
            int i17 = (int) ((iMin * 2) + (f16 * 2.0f));
            canvas.drawBitmap(Bitmap.createScaledBitmap(bitmap, (bitmap.getWidth() * i17) / bitmap.getHeight(), i17, false), width - (r5 >>> 1), i16 - (i17 >>> 1), (Paint) null);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarCover");
    }
}
