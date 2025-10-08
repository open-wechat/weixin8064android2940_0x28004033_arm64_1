package b3;

import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.q3;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a */
    public static final q0 f11477a = new n(p0.f293213d);

    public o(d asyncTypefaceCache, th5.l injectedContext, int i16, kotlin.jvm.internal.i iVar) {
        asyncTypefaceCache = (i16 & 1) != 0 ? new d() : asyncTypefaceCache;
        injectedContext = (i16 & 2) != 0 ? th5.m.f364638d : injectedContext;
        kotlin.jvm.internal.o.g(asyncTypefaceCache, "asyncTypefaceCache");
        kotlin.jvm.internal.o.g(injectedContext, "injectedContext");
        y0.a(f11477a.plus(injectedContext).plus(new q3((q2) injectedContext.get(p2.f293217d))));
    }
}
