package nb4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f309695a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f309696b = new ConcurrentHashMap();

    public static void b(k kVar, String path, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, Object obj) {
        int i36 = (i29 & 8) != 0 ? 0 : i18;
        int i37 = (i29 & 16) != 0 ? -1 : i19;
        int i38 = (i29 & 32) != 0 ? -1 : i26;
        int i39 = (i29 & 64) != 0 ? -1 : i27;
        int i46 = (i29 & 128) != 0 ? -1 : i28;
        kVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        if (path.length() > 0) {
            m2.j("MicroMsg.VLogMaterialsInfoCache", "putCache, path:" + path + ", width:" + i16 + ", height:height, rotate:" + i36 + ", cropLeft:" + i37 + ", cropTop:" + i38 + ", cropRight:" + i39 + ", cropBottom:" + i46, null);
            f309696b.put(path, new a(i16, i17, i36, i37, i38, i39, i46));
        }
    }

    public final a a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (path.length() == 0) {
            return null;
        }
        return (a) f309696b.get(path);
    }
}
