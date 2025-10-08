package s3;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes.dex */
public abstract class j {
    public static ActivityOptions a(Context context, int i16, int i17) {
        return ActivityOptions.makeCustomAnimation(context, i16, i17);
    }

    public static ActivityOptions b(View view, int i16, int i17, int i18, int i19) {
        return ActivityOptions.makeScaleUpAnimation(view, i16, i17, i18, i19);
    }

    public static ActivityOptions c(View view, Bitmap bitmap, int i16, int i17) {
        return ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i16, i17);
    }
}
