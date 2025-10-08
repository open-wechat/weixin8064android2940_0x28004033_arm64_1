package b83;

import android.util.ArrayMap;
import java.io.Closeable;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class j implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f13058d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayMap f13059e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayMap f13060f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f13061g;

    public j(x0 glScope) {
        kotlin.jvm.internal.o.g(glScope, "glScope");
        this.f13058d = glScope;
        this.f13059e = new ArrayMap();
        this.f13060f = new ArrayMap();
    }

    public final void a(c renderTarget) {
        x0 x0Var = this.f13058d;
        a83.l lVar = a83.m.f1590e;
        kotlin.jvm.internal.o.g(renderTarget, "renderTarget");
        kotlinx.coroutines.l.d(x0Var, new a83.m(new a83.h(renderTarget)), null, new i(renderTarget, null), 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13061g = true;
        this.f13060f.clear();
        this.f13059e.clear();
    }
}
