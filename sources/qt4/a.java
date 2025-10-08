package qt4;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f340144a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f340145b;

    public final boolean a() {
        if (f340145b == null) {
            String str = Build.BRAND;
            String str2 = Build.MANUFACTURER;
            m2.j("MicroMsg.Vendor.Honor", "Build.BRAND:" + str + ", manufacture:" + str2, null);
            f340145b = Boolean.valueOf(i0.n("HONOR", str, true) && i0.n("HONOR", str2, true));
        }
        Boolean bool = f340145b;
        o.e(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }
}
