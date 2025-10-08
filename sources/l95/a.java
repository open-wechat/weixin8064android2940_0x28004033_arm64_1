package l95;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f296893a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f296894b;

    /* renamed from: c, reason: collision with root package name */
    public int f296895c;

    /* renamed from: d, reason: collision with root package name */
    public final long f296896d = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f296897e = true;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f296898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f296899g;

    public a(b bVar, ByteBuffer byteBuffer, boolean z16) {
        this.f296899g = bVar;
        this.f296893a = byteBuffer;
        this.f296894b = z16;
    }

    public final ByteBuffer a() {
        boolean z16;
        if (!this.f296894b || System.currentTimeMillis() - this.f296896d <= 200) {
            z16 = this.f296897e;
        } else {
            b();
            z16 = false;
        }
        if (z16) {
            return this.f296893a;
        }
        return null;
    }

    public final synchronized void b() {
        if (!this.f296894b) {
            int i16 = this.f296895c;
            this.f296895c = i16 + 1;
            if (i16 % 50 == 0) {
                m2.j("MicroMsg.MTR.BufferManager", "current byte not allow to recycle", null);
            }
            return;
        }
        if (this.f296898f) {
            m2.j("MicroMsg.MTR.BufferManager", "already recyclered", null);
            return;
        }
        this.f296898f = true;
        this.f296897e = false;
        ByteBuffer byteBuffer = this.f296893a;
        if (byteBuffer != null) {
            this.f296899g.a(byteBuffer);
        }
    }
}
