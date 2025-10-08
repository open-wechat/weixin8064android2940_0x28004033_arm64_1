package fk;

import com.eclipsesource.mmv8.InSandboxByteBuffer;

/* loaded from: classes6.dex */
public final class y3 implements com.tencent.mm.plugin.appbrand.jsruntime.g1 {

    /* renamed from: e, reason: collision with root package name */
    public static final x3 f230177e = new x3(null);

    /* renamed from: d, reason: collision with root package name */
    public final InSandboxByteBuffer f230178d;

    public y3(InSandboxByteBuffer inSandboxByteBuffer, kotlin.jvm.internal.i iVar) {
        this.f230178d = inSandboxByteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f230178d.release();
    }
}
