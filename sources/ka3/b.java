package ka3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static b f288003c;

    /* renamed from: a, reason: collision with root package name */
    public final Context f288004a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f288005b = new ConcurrentHashMap();

    public b(Context context) {
        this.f288004a = context;
    }

    public static synchronized void a(Context context) {
        if (f288003c != null) {
            return;
        }
        m2.j("MicroMsg.Audio.AudioPlayerCoreService", "create", null);
        f288003c = new b(context);
    }

    public static void b(Class cls, a aVar) {
        if (aVar != null) {
            if (f288003c == null) {
                a(null);
            }
            f288003c.f288005b.put(cls, aVar);
        }
    }

    public static a c(Class cls) {
        if (f288003c == null) {
            a(null);
        }
        a aVar = (a) f288003c.f288005b.get(cls);
        if (aVar != null) {
            return aVar;
        }
        return null;
    }
}
