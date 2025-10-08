package rv4;

import android.os.Build;

/* loaded from: classes7.dex */
public abstract class b {
    public static String a() {
        String str = Build.CPU_ABI;
        d.a("plugin.so", "Capable cpu abi = " + str);
        return str;
    }
}
