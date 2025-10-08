package t42;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class g1 {
    public g1(kotlin.jvm.internal.i iVar) {
    }

    public final int a(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        Resources resources = context.getResources();
        int i16 = resources.getDisplayMetrics().widthPixels;
        int i17 = resources.getDisplayMetrics().heightPixels;
        if (i16 > i17) {
            i16 = i17;
        }
        float dimensionPixelOffset = (i16 * 0.75f) - resources.getDimensionPixelOffset(R.dimen.f36506cn);
        float dimension = resources.getDimension(R.dimen.f36517cy);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCardJumperObserver", "getMaxWidth: itemWidth=" + dimensionPixelOffset + ", maxWidth=" + dimension, null);
        if (dimensionPixelOffset > dimension) {
            dimensionPixelOffset = dimension;
        }
        return (int) dimensionPixelOffset;
    }
}
