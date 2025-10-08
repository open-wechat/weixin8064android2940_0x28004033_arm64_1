package b95;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class u implements k95.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13634a;

    public u(v vVar) {
        this.f13634a = vVar;
    }

    public void a(ByteBuffer bytes, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        bytes.clear();
        c95.c cVar = this.f13634a.f13639h;
        cVar.getClass();
        bytes.clear();
        Integer.valueOf(cVar.f21103c.B(bytes, bytes.capacity(), i16, i17, i18, i19)).intValue();
    }
}
