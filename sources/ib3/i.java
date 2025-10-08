package ib3;

import cc4.s0;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes10.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final s0 f269209a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f269210b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f269211c;

    /* renamed from: d, reason: collision with root package name */
    public final c f269212d;

    public i(s0 thumbFetcherFactory) {
        o.g(thumbFetcherFactory, "thumbFetcherFactory");
        this.f269209a = thumbFetcherFactory;
        this.f269210b = new HashMap();
        this.f269211c = y0.b();
        this.f269212d = new c(this);
    }

    public final a a(cc4.a aVar) {
        HashMap map = this.f269210b;
        Object aVar2 = map.get(aVar);
        if (aVar2 == null) {
            aVar2 = new a(null, null, null, null, null, null, 63, null);
            map.put(aVar, aVar2);
        }
        return (a) aVar2;
    }
}
