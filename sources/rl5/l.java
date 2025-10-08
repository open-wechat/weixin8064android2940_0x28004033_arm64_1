package rl5;

import bm5.p;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class l extends p {

    /* renamed from: e, reason: collision with root package name */
    public boolean f346915e;

    @Override // bm5.p, bm5.f0
    public void C1(bm5.k kVar, long j16) throws EOFException {
        if (this.f346915e) {
            kVar.skip(j16);
            return;
        }
        try {
            super.C1(kVar, j16);
        } catch (IOException e16) {
            this.f346915e = true;
            a(e16);
        }
    }

    public abstract void a(IOException iOException);

    @Override // bm5.p, bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f346915e) {
            return;
        }
        try {
            super.close();
        } catch (IOException e16) {
            this.f346915e = true;
            a(e16);
        }
    }

    @Override // bm5.p, bm5.f0, java.io.Flushable
    public void flush() {
        if (this.f346915e) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e16) {
            this.f346915e = true;
            a(e16);
        }
    }
}
