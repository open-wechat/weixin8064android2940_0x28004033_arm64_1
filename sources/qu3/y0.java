package qu3;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class y0 {
    public static ImageView a(Context context, PhotosContent photosContent, int i16, int i17) {
        FrameLayout.LayoutParams layoutParamsE;
        SnsMethodCalculate.markStartTimeMs("getActionIconView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AddWeAppIconHelper");
        if (context == null || photosContent == null) {
            SnsMethodCalculate.markEndTimeMs("getActionIconView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AddWeAppIconHelper");
            return null;
        }
        try {
            layoutParamsE = photosContent.e(i16);
        } catch (Throwable th6) {
            m2.e("AddWeAppIconHelper", th6.toString(), null);
        }
        if (layoutParamsE == null) {
            m2.e("AddWeAppIconHelper", "getEachImageViewLayoutParams is null", null);
            SnsMethodCalculate.markEndTimeMs("getActionIconView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AddWeAppIconHelper");
            return null;
        }
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(layoutParamsE);
        layoutParams.width = i17;
        layoutParams.height = i17;
        imageView.setImageDrawable(is4.a.i(context, R.drawable.bpt));
        imageView.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("getActionIconView", "com.tencent.mm.plugin.sns.ad.timeline.helper.AddWeAppIconHelper");
        return imageView;
    }
}
