package ri0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e1 f346149d = new e1();

    public e1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        um0.g gVar = um0.i.f374260a;
        return ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }
}
