package uo1;

import android.util.ArrayMap;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import to1.h;
import to1.l;
import to1.m;

/* loaded from: classes13.dex */
public final class e implements Closeable {

    /* renamed from: d */
    public final x0 f374634d;

    /* renamed from: e */
    public final ArrayMap f374635e;

    /* renamed from: f */
    public final ArrayMap f374636f;

    /* renamed from: g */
    public volatile boolean f374637g;

    public e(x0 glScope) {
        o.g(glScope, "glScope");
        this.f374634d = glScope;
        this.f374635e = new ArrayMap();
        this.f374636f = new ArrayMap();
    }

    public final synchronized b a(String key) {
        o.g(key, "key");
        return (b) this.f374635e.get(key);
    }

    public final void b(b renderTarget) {
        x0 x0Var = this.f374634d;
        l lVar = m.f366161e;
        o.g(renderTarget, "renderTarget");
        kotlinx.coroutines.l.d(x0Var, new m(new h(renderTarget)), null, new d(renderTarget, null), 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f374637g = true;
        this.f374636f.clear();
        this.f374635e.clear();
    }
}
