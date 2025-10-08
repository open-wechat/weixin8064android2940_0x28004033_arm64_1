package bm5;

import java.nio.channels.ReadableByteChannel;

/* loaded from: classes14.dex */
public interface m extends h0, ReadableByteChannel {
    o G(long j16);

    String G0(long j16);

    String V0();

    boolean d(long j16);

    void d1(long j16);

    long e1(f0 f0Var);

    k getBuffer();

    k l();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j16);

    long t0();

    boolean u1();

    long v1();

    void y1(k kVar, long j16);
}
