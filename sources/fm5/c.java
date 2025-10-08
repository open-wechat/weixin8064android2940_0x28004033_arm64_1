package fm5;

import vm5.i;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile b f231899a;

    static {
        b bVar = b.DONT_CACHE;
        f231899a = bVar;
        boolean z16 = true;
        if (!(!i.f384693a)) {
            f231899a = bVar;
        } else if (f231899a == bVar) {
            try {
                Class.forName("org.brotli.dec.BrotliInputStream");
            } catch (Exception | NoClassDefFoundError unused) {
                z16 = false;
            }
            f231899a = z16 ? b.CACHED_AVAILABLE : b.CACHED_UNAVAILABLE;
        }
    }
}
