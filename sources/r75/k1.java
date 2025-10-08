package r75;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class k1 extends c0 {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f343049e;

    /* JADX WARN: Illegal instructions before constructor call */
    public k1(String name, List cacheList, int i16, di5.l creator, WeakReference weakReference, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 2) != 0) {
            cacheList = Collections.synchronizedList(new ArrayList());
            kotlin.jvm.internal.o.f(cacheList, "synchronizedList(...)");
        }
        i16 = (i17 & 4) != 0 ? 20 : i16;
        weakReference = (i17 & 16) != 0 ? null : weakReference;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(cacheList, "cacheList");
        kotlin.jvm.internal.o.g(creator, "creator");
        super(name, cacheList, i16, creator);
        this.f343049e = weakReference;
    }
}
