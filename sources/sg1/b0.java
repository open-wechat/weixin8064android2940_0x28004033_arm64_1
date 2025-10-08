package sg1;

import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;

/* loaded from: classes12.dex */
public final class b0 implements kotlinx.coroutines.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.o0 f355802d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.o0 f355803e;

    /* renamed from: f, reason: collision with root package name */
    public final String f355804f;

    public b0(kotlinx.coroutines.o0 poolDispatcher, kotlinx.coroutines.o0 mainDispatcher, String tag, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            mainDispatcher = kotlinx.coroutines.internal.b0.f293133a;
        }
        tag = (i16 & 4) != 0 ? "MM.Mig.MigrationScope" : tag;
        kotlin.jvm.internal.o.g(poolDispatcher, "poolDispatcher");
        kotlin.jvm.internal.o.g(mainDispatcher, "mainDispatcher");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f355802d = poolDispatcher;
        this.f355803e = mainDispatcher;
        this.f355804f = tag;
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        th5.l lVarPlus = ((b3) r3.a(null, 1, null)).plus(this.f355802d);
        int i16 = kotlinx.coroutines.q0.J0;
        return lVarPlus.plus(new a0(kotlinx.coroutines.p0.f293213d, this));
    }
}
