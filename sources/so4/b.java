package so4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f357772a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f357773b;

    static {
        new HashMap();
        f357773b = Pattern.compile(" +");
    }

    public static boolean a(Context context, String str, String str2) {
        a aVar;
        String[] strArrSplit = f357773b.split(str);
        HashMap map = f357772a;
        synchronized (map) {
            aVar = (a) map.get(strArrSplit[0]);
        }
        if (aVar == null) {
            return false;
        }
        m2.j("MicroMsg.UnifiedCommandProcessor", "Command: %s", strArrSplit[0]);
        return aVar.a(context, strArrSplit, str2);
    }

    public static void b(a aVar, String... strArr) {
        synchronized (f357772a) {
            for (String str : strArr) {
                m2.j("MicroMsg.UnifiedCommandProcessor", "Registered command: %s", str);
            }
        }
    }

    public static void c(String... strArr) {
        synchronized (f357772a) {
            for (String str : strArr) {
                f357772a.remove(str);
                m2.j("MicroMsg.UnifiedCommandProcessor", "Unregistered command: %s", str);
            }
        }
    }
}
