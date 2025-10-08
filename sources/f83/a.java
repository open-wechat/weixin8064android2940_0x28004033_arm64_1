package f83;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f227321a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f227322b;

    /* renamed from: c, reason: collision with root package name */
    public final int f227323c;

    /* renamed from: d, reason: collision with root package name */
    public final long f227324d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f227325e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f227326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f227327g;

    public a(b bVar, byte[] bArr, ByteBuffer byteBuffer, int i16, kotlin.jvm.internal.i iVar) {
        bArr = (i16 & 1) != 0 ? null : bArr;
        byteBuffer = (i16 & 2) != 0 ? null : byteBuffer;
        this.f227327g = bVar;
        this.f227321a = bArr;
        this.f227322b = byteBuffer;
        int i17 = byteBuffer != null ? 1 : 0;
        this.f227323c = i17;
        bVar.f227331g += i17;
        this.f227324d = System.currentTimeMillis();
        this.f227325e = true;
    }

    public final synchronized void a() {
        if (this.f227326f) {
            m2.j("MicroMsg.MTR.BufferManager", "already recyclered", null);
            return;
        }
        this.f227327g.f227331g -= this.f227323c;
        this.f227326f = true;
        this.f227325e = false;
        byte[] bArr = this.f227321a;
        if (bArr != null) {
            this.f227327g.b(bArr);
        } else {
            ByteBuffer byteBuffer = this.f227322b;
            if (byteBuffer != null) {
                this.f227327g.c(byteBuffer);
            }
        }
    }
}
