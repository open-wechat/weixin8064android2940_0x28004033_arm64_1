package u01;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes14.dex */
public abstract class n0 {
    public static final m0 a() {
        Context context = a3.f181960a;
        if (w4.o(context)) {
            return m0.CELLULAR_2G;
        }
        if (w4.p(context)) {
            return m0.CELLULAR_3G;
        }
        if (w4.q(context)) {
            return m0.CELLULAR_4G;
        }
        if (w4.r(context)) {
            return m0.CELLULAR_5G;
        }
        int i16 = w4.i(context);
        return i16 != -1 ? i16 != 0 ? m0.UNKNOWN : m0.WIFI : m0.NON;
    }
}
