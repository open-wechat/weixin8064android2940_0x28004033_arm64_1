package vm5;

import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class f extends FilterInputStream {
    public f(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
