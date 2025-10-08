package a81;

import java.nio.ByteBuffer;
import java.util.Timer;

/* loaded from: classes8.dex */
public interface k {
    void a(String str, int i16);

    void b(Timer timer);

    Timer c();

    void close();

    void d(String str);

    void e(ByteBuffer byteBuffer);

    String getTaskId();

    boolean isOpen();
}
