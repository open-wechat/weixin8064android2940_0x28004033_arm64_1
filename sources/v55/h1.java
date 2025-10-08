package v55;

import android.content.Context;

/* loaded from: classes8.dex */
public abstract class h1 {
    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        new g1();
    }

    public static String a(Context context, String str) {
        String packageName = context.getPackageName();
        return str.startsWith(packageName) ? str.substring(packageName.length()) : str;
    }
}
