package c41;

import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f19486a = new ConcurrentHashMap(5);

    public c0 a(String str) {
        return (c0) this.f19486a.get(str);
    }

    public void b(String str) {
        this.f19486a.remove(str);
    }
}
