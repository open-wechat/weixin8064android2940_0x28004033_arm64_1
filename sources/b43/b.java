package b43;

import com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class b extends com.tencent.mm.plugin.appbrand.jsruntime.a {

    /* renamed from: b, reason: collision with root package name */
    public final BufferURLManager f11858b;

    public b(BufferURLManager impl) {
        kotlin.jvm.internal.o.g(impl, "impl");
        this.f11858b = impl;
        a aVar = new a(this);
        synchronized (impl.f51288b) {
            impl.f51288b.add(aVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.d1
    public ByteBuffer a(String str) {
        return this.f11858b.c(str);
    }
}
