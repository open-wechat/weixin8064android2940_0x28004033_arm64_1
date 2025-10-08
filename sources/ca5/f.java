package ca5;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class f implements Iterable, AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public int f21480d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Handle f21481e;

    /* renamed from: f, reason: collision with root package name */
    public final PreparedStatement f21482f;

    /* renamed from: g, reason: collision with root package name */
    public final e f21483g;

    public f(Handle handle, PreparedStatement preparedStatement, e eVar) {
        this.f21481e = handle;
        this.f21482f = preparedStatement;
        this.f21483g = eVar;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f21480d >= 2) {
            return;
        }
        this.f21482f.finalizeStatement();
        this.f21481e.invalidate();
        this.f21480d = 2;
    }

    public void finalize() {
        if (this.f21480d < 2) {
            throw new AssertionError("WCDBLazyResult not closed!");
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        if (this.f21480d >= 1) {
            throw new IllegalStateException("WCDBLazyResult is reentrant or closed");
        }
        this.f21480d = 1;
        return new d(this, null);
    }
}
