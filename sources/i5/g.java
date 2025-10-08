package i5;

import java.io.Closeable;

/* loaded from: classes11.dex */
public interface g extends Closeable {
    void bindBlob(int i16, byte[] bArr);

    void bindDouble(int i16, double d16);

    void bindLong(int i16, long j16);

    void bindNull(int i16);

    void bindString(int i16, String str);
}
