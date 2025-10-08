package sm5;

import vm5.i;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f357556a = {40, -75, 47, -3};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f357557b = {42, 77, 24};

    /* renamed from: c, reason: collision with root package name */
    public static volatile b f357558c;

    static {
        b bVar = b.DONT_CACHE;
        f357558c = bVar;
        boolean z16 = true;
        if (!(!i.f384693a)) {
            f357558c = bVar;
        } else if (f357558c == bVar) {
            try {
                Class.forName("com.github.luben.zstd.ZstdInputStream");
            } catch (Exception | NoClassDefFoundError unused) {
                z16 = false;
            }
            f357558c = z16 ? b.CACHED_AVAILABLE : b.CACHED_UNAVAILABLE;
        }
    }
}
