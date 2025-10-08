package fk2;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class g5 {

    /* renamed from: a, reason: collision with root package name */
    public static final g5 f230342a = new g5();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f230343b = new ConcurrentHashMap();

    public final void a(String mediaId, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ConcurrentHashMap concurrentHashMap = f230343b;
        s.e.a(concurrentHashMap.get(mediaId));
        if (z16) {
            return;
        }
        s.e.a(concurrentHashMap.remove(mediaId));
    }
}
