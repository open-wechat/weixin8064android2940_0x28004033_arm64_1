package u75;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class u implements h85.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f371201a;

    public u(v vVar) {
        this.f371201a = vVar;
    }

    public void a(ByteBuffer bytes, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        bytes.clear();
        y75.c cVar = this.f371201a.f371217h;
        cVar.getClass();
        bytes.clear();
        cVar.f432804c.B(bytes, bytes.capacity(), i16, i17, i18, i19);
    }
}
