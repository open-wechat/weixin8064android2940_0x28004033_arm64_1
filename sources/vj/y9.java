package vj;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.feature.emoji.wa;
import com.tencent.mm.view.SmileyPanelImpl;

/* loaded from: classes7.dex */
public abstract class y9 {
    public static int a(Context context) throws Resources.NotFoundException {
        int i16;
        ((wa) ((com.tencent.mm.feature.emoji.api.d7) bv4.n0.c(com.tencent.mm.feature.emoji.api.d7.class))).getClass();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.w7);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.dj);
        boolean zIsInMultiWindowMode = false;
        boolean z16 = context.getResources().getConfiguration().orientation == 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (eo.h.c(24)) {
                zIsInMultiWindowMode = activity.isInMultiWindowMode();
            }
        }
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        if (!z16 || zIsInMultiWindowMode) {
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.w2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmileyPanelFeatureService", "getRecommendHeight: %s, %s, %s, %s", Boolean.valueOf(z16), Boolean.valueOf(zIsInMultiWindowMode), Integer.valueOf(dimensionPixelOffset3), Integer.valueOf(point.y));
            int i17 = point.y;
            if (i17 <= 0 || dimensionPixelOffset3 <= (i16 = i17 / 2)) {
                return dimensionPixelOffset3;
            }
        } else {
            i16 = (point.y / 2) - dimensionPixelOffset2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmileyPanelFeatureService", "getRecommendHeight: %s, %s", Integer.valueOf(i16), Integer.valueOf(dimensionPixelOffset));
            if (i16 <= 0 || i16 >= dimensionPixelOffset) {
                return dimensionPixelOffset;
            }
        }
        return i16;
    }

    public static SmileyPanel b(Context context) {
        ((wa) ((com.tencent.mm.feature.emoji.api.d7) bv4.n0.c(com.tencent.mm.feature.emoji.api.d7.class))).getClass();
        return new SmileyPanelImpl(context, false);
    }

    public static SmileyPanel c(Context context, boolean z16) {
        ((wa) ((com.tencent.mm.feature.emoji.api.d7) bv4.n0.c(com.tencent.mm.feature.emoji.api.d7.class))).getClass();
        return new SmileyPanelImpl(context, z16);
    }

    public static x9 d() {
        ((wa) ((com.tencent.mm.feature.emoji.api.d7) bv4.n0.c(com.tencent.mm.feature.emoji.api.d7.class))).getClass();
        return new com.tencent.mm.pluginsdk.ui.chat.j8();
    }
}
