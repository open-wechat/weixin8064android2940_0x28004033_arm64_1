package xl1;

import android.database.Cursor;
import java.io.Closeable;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class g implements Iterable, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final Cursor f424667d;

    public g(Cursor cursor) {
        this.f424667d = cursor;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f424667d.close();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new f(this, null);
    }

    public abstract Object j(Cursor cursor);
}
