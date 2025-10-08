package po2;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;

/* loaded from: classes12.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f329194a = {R.attr.state_pressed};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f329195b = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f329196c = {R.attr.state_selected};

    public static int a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return x3.b.i(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }
}
