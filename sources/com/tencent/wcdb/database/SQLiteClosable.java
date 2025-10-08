package com.tencent.wcdb.database;

import java.io.Closeable;

/* loaded from: classes10.dex */
public abstract class SQLiteClosable implements Closeable {
    private int mReferenceCount = 1;

    public void acquireReference() {
        synchronized (this) {
            int i16 = this.mReferenceCount;
            if (i16 <= 0) {
                throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
            }
            this.mReferenceCount = i16 + 1;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public abstract void onAllReferencesReleased();

    @Deprecated
    public void onAllReferencesReleasedFromContainer() {
        onAllReferencesReleased();
    }

    public void releaseReference() {
        boolean z16;
        synchronized (this) {
            z16 = true;
            int i16 = this.mReferenceCount - 1;
            this.mReferenceCount = i16;
            if (i16 != 0) {
                z16 = false;
            }
        }
        if (z16) {
            onAllReferencesReleased();
        }
    }

    @Deprecated
    public void releaseReferenceFromContainer() {
        boolean z16;
        synchronized (this) {
            z16 = true;
            int i16 = this.mReferenceCount - 1;
            this.mReferenceCount = i16;
            if (i16 != 0) {
                z16 = false;
            }
        }
        if (z16) {
            onAllReferencesReleased();
        }
    }
}
