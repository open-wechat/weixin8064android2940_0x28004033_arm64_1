package fa5;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a */
    public final ConcurrentHashMap f227651a;

    /* renamed from: b */
    public final e f227652b;

    public f(String ua6, String cacheDir) {
        o.g(ua6, "ua");
        o.g(cacheDir, "cacheDir");
        this.f227651a = new ConcurrentHashMap();
        e eVar = new e(this);
        this.f227652b = eVar;
        eVar.init(ua6, cacheDir);
    }
}
