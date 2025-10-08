package u75;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class r5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r5 f371155d = new r5();

    public r5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ByteBuffer buf = (ByteBuffer) obj;
        kotlin.jvm.internal.o.g(buf, "buf");
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.z(buf, buf.capacity(), -1);
        return oh5.f0.f319900a;
    }
}
