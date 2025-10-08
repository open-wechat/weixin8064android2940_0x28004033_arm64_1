package r95;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f343661a = y0.a(p1.f293216c);

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f343662b = new ConcurrentHashMap();

    public final void a(String tag, boolean z16) {
        Object objPutIfAbsent;
        o.g(tag, "tag");
        ConcurrentHashMap concurrentHashMap = this.f343662b;
        Object aVar = concurrentHashMap.get(tag);
        if (aVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(tag, (aVar = new a(tag)))) != null) {
            aVar = objPutIfAbsent;
        }
        a aVar2 = (a) aVar;
        if (aVar2.f343659e == 0) {
            aVar2.f343659e = System.currentTimeMillis();
        }
        if (!z16) {
            aVar2.f343657c++;
        } else {
            aVar2.f343656b++;
            aVar2.f343658d = System.currentTimeMillis();
        }
    }
}
