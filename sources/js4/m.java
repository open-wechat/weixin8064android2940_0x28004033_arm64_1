package js4;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public abstract class m {
    public static Resources a(Context context) {
        Resources resources = context != null ? context.getResources() : null;
        return resources instanceof i ? resources : a3.f181964e;
    }

    public static String b(Context context, int i16) {
        return a(context).getString(i16);
    }
}
