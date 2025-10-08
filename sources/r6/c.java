package r6;

import coil.memory.MemoryCache$Key;
import coil.size.Size;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import o6.h;
import ph5.p0;
import t6.a0;
import t6.n;
import t6.z;
import v6.j;
import v6.p;
import z6.k;
import z6.l;

/* loaded from: classes12.dex */
public final class c implements e {

    /* renamed from: a */
    public final k6.c f342709a;

    /* renamed from: b */
    public final l6.a f342710b;

    /* renamed from: c */
    public final l6.c f342711c;

    /* renamed from: d */
    public final a0 f342712d;

    /* renamed from: e */
    public final n f342713e;

    /* renamed from: f */
    public final z f342714f;

    /* renamed from: g */
    public final l f342715g;

    /* renamed from: h */
    public final h f342716h;

    public c(k6.c registry, l6.a bitmapPool, l6.c referenceCounter, a0 strongMemoryCache, n memoryCacheService, z requestService, l systemCallbacks, h drawableDecoder, k kVar) {
        o.g(registry, "registry");
        o.g(bitmapPool, "bitmapPool");
        o.g(referenceCounter, "referenceCounter");
        o.g(strongMemoryCache, "strongMemoryCache");
        o.g(memoryCacheService, "memoryCacheService");
        o.g(requestService, "requestService");
        o.g(systemCallbacks, "systemCallbacks");
        o.g(drawableDecoder, "drawableDecoder");
        this.f342709a = registry;
        this.f342710b = bitmapPool;
        this.f342711c = referenceCounter;
        this.f342712d = strongMemoryCache;
        this.f342713e = memoryCacheService;
        this.f342714f = requestService;
        this.f342715g = systemCallbacks;
        this.f342716h = drawableDecoder;
    }

    public final MemoryCache$Key a(j request, Object data, q6.g fetcher, Size size) {
        o.g(request, "request");
        o.g(data, "data");
        o.g(fetcher, "fetcher");
        o.g(size, "size");
        String strC = fetcher.c(data);
        if (strC == null) {
            return null;
        }
        List list = request.f379189j;
        boolean zIsEmpty = list.isEmpty();
        p pVar = request.f379191l;
        if (zIsEmpty) {
            return new MemoryCache$Key.Complex(strC, p0.f327427d, null, pVar.d());
        }
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() - 1 < 0) {
            return new MemoryCache$Key.Complex(strC, arrayList, size, pVar.d());
        }
        s.e.a(list.get(0));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(r6.d r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.c.b(r6.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(coil.memory.MemoryCache$Key r17, t6.r r18, v6.j r19, coil.size.Size r20) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.c.c(coil.memory.MemoryCache$Key, t6.r, v6.j, coil.size.Size):boolean");
    }
}
