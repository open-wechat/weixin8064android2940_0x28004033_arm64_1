package n95;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f309461a = y0.a(p1.f293216c);

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f309462b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f309463c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public int f309464d;

    public final void a(String tag, boolean z16) {
        Object objPutIfAbsent;
        o.g(tag, "tag");
        ConcurrentHashMap concurrentHashMap = this.f309462b;
        Object aVar = concurrentHashMap.get(tag);
        if (aVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(tag, (aVar = new a(tag)))) != null) {
            aVar = objPutIfAbsent;
        }
        a aVar2 = (a) aVar;
        if (aVar2.f309456e == 0) {
            aVar2.f309456e = System.currentTimeMillis();
        }
        if (!z16) {
            aVar2.f309454c++;
        } else {
            aVar2.f309453b++;
            aVar2.f309455d = System.currentTimeMillis();
        }
    }
}
