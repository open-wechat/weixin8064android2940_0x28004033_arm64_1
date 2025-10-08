package i85;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f268362a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f268363b;

    /* renamed from: c, reason: collision with root package name */
    public int f268364c;

    /* renamed from: d, reason: collision with root package name */
    public final long f268365d = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f268366e = true;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f268367f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f268368g;

    public a(b bVar, ByteBuffer byteBuffer, boolean z16) {
        this.f268368g = bVar;
        this.f268362a = byteBuffer;
        this.f268363b = z16;
    }

    public final ByteBuffer a() {
        boolean z16;
        if (!this.f268363b || System.currentTimeMillis() - this.f268365d <= 200) {
            z16 = this.f268366e;
        } else {
            b();
            z16 = false;
        }
        if (z16) {
            return this.f268362a;
        }
        return null;
    }

    public final synchronized void b() {
        if (!this.f268363b) {
            int i16 = this.f268364c;
            this.f268364c = i16 + 1;
            if (i16 % 50 == 0) {
                n85.c.f309425a.i("MicroMsg.MTR.BufferManager", "current byte not allow to recycle", new Object[0]);
            }
            return;
        }
        if (this.f268367f) {
            n85.c.f309425a.i("MicroMsg.MTR.BufferManager", "already recyclered", new Object[0]);
            return;
        }
        this.f268367f = true;
        this.f268366e = false;
        ByteBuffer byteBuffer = this.f268362a;
        if (byteBuffer != null) {
            this.f268368g.a(byteBuffer);
        }
    }
}
