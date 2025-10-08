package t6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;

/* loaded from: classes12.dex */
public final class v implements a0 {

    /* renamed from: b, reason: collision with root package name */
    public final d0 f361734b;

    /* renamed from: c, reason: collision with root package name */
    public final l6.c f361735c;

    /* renamed from: d, reason: collision with root package name */
    public final u f361736d;

    public v(d0 weakMemoryCache, l6.c referenceCounter, int i16, z6.k kVar) {
        kotlin.jvm.internal.o.g(weakMemoryCache, "weakMemoryCache");
        kotlin.jvm.internal.o.g(referenceCounter, "referenceCounter");
        this.f361734b = weakMemoryCache;
        this.f361735c = referenceCounter;
        this.f361736d = new u(this, i16);
    }

    @Override // t6.a0
    public synchronized void a(int i16) {
        if (i16 >= 40) {
            synchronized (this) {
                this.f361736d.trimToSize(-1);
            }
        } else {
            boolean z16 = false;
            if (10 <= i16 && i16 < 20) {
                z16 = true;
            }
            if (z16) {
                u uVar = this.f361736d;
                uVar.trimToSize(uVar.size() / 2);
            }
        }
    }

    @Override // t6.a0
    public synchronized r b(MemoryCache$Key key) {
        kotlin.jvm.internal.o.g(key, "key");
        return (r) this.f361736d.get(key);
    }

    @Override // t6.a0
    public synchronized void c(MemoryCache$Key key, Bitmap bitmap, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int iA = z6.a.a(bitmap);
        if (iA > this.f361736d.maxSize()) {
            if (((t) this.f361736d.remove(key)) == null) {
                this.f361734b.c(key, bitmap, z16, iA);
            }
        } else {
            this.f361735c.c(bitmap);
            this.f361736d.put(key, new t(bitmap, z16, iA));
        }
    }
}
