package eo;

import android.content.Context;
import android.content.res.Resources;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class j0 {
    public static int a(Context context, int i16) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
            return identifier != 0 ? resources.getDimensionPixelSize(identifier) : i16;
        } catch (Resources.NotFoundException e16) {
            m2.n("MicroMsg.ResourceCompat", e16, "get res of status_bar_height fail", new Object[0]);
            return i16;
        }
    }
}
