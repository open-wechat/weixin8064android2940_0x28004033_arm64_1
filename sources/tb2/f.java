package tb2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public final int f363006d;

    /* renamed from: e, reason: collision with root package name */
    public final String f363007e;

    public f(int i16, String tag) {
        o.g(tag, "tag");
        this.f363006d = i16;
        this.f363007e = tag;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized void clear() {
        m2.j("LiveContext", "clear(" + hashCode() + ')', null);
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        m2.j("LiveContext", "put(" + hashCode() + ") ,buContext(" + this.f363006d + ") buContextTag(" + this.f363007e + ")," + obj, null);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object remove(Object obj) {
        m2.j("LiveContext", "remove(" + hashCode() + ") " + obj, null);
        return super.remove(obj);
    }
}
