package t6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;

/* loaded from: classes12.dex */
public final class e implements a0 {

    /* renamed from: b, reason: collision with root package name */
    public final d0 f361686b;

    public e(d0 weakMemoryCache) {
        kotlin.jvm.internal.o.g(weakMemoryCache, "weakMemoryCache");
        this.f361686b = weakMemoryCache;
    }

    @Override // t6.a0
    public void a(int i16) {
    }

    @Override // t6.a0
    public r b(MemoryCache$Key key) {
        kotlin.jvm.internal.o.g(key, "key");
        return null;
    }

    @Override // t6.a0
    public void c(MemoryCache$Key key, Bitmap bitmap, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f361686b.c(key, bitmap, z16, z6.a.a(bitmap));
    }
}
