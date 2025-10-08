package qt4;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f340154a;

    public static boolean a() {
        if (f340154a == null) {
            String str = Build.BRAND;
            m2.j("MicroMsg.Vendor.OnePlus", "Build.BRAND = %s", str);
            if (str.toLowerCase().contains("oneplus")) {
                f340154a = Boolean.TRUE;
            } else {
                f340154a = Boolean.FALSE;
            }
        }
        return f340154a.booleanValue();
    }
}
