package p71;

import h9.j;
import i9.i;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a */
    public final i9.c f325574a;

    /* renamed from: b */
    public final i f325575b;

    /* renamed from: c */
    public final ConcurrentHashMap f325576c;

    /* renamed from: d */
    public final j f325577d;

    public f(i9.c cache, i cacheDataSourceFactory) {
        o.g(cache, "cache");
        o.g(cacheDataSourceFactory, "cacheDataSourceFactory");
        this.f325574a = cache;
        this.f325575b = cacheDataSourceFactory;
        this.f325576c = new ConcurrentHashMap();
        this.f325577d = new e(this);
    }
}
