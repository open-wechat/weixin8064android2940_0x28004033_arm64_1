package d8;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public interface f {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f208750a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean a();

    void b(ByteBuffer byteBuffer);

    int c();

    int d();

    void e();

    ByteBuffer f();

    void flush();

    boolean g(int i16, int i17, int i18);

    boolean h();

    void reset();
}
