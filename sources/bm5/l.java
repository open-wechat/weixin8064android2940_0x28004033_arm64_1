package bm5;

import java.nio.channels.WritableByteChannel;

/* loaded from: classes14.dex */
public interface l extends f0, WritableByteChannel {
    l D0();

    l J0(String str);

    l U(long j16);

    l e(int i16);

    @Override // bm5.f0, java.io.Flushable
    void flush();

    k l();

    l m(int i16);

    l m1(int i16);

    l v0();

    l write(byte[] bArr);

    l x(long j16);
}
