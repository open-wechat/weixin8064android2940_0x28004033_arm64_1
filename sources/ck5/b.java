package ck5;

import java.util.concurrent.ConcurrentHashMap;
import jk5.c0;
import jk5.u;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterable f24603a;

    public b(c0 storageManager, Iterable samWithReceiverResolvers) {
        o.g(storageManager, "storageManager");
        o.g(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f24603a = samWithReceiverResolvers;
        String str = u.f280824d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }
}
