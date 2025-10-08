package tp4;

import java.io.IOException;

/* loaded from: classes8.dex */
public final class f extends IOException {

    /* renamed from: d, reason: collision with root package name */
    public final int f366502d;

    /* renamed from: e, reason: collision with root package name */
    public final IOException f366503e;

    public f(int i16, IOException iOException) {
        this.f366502d = i16;
        this.f366503e = iOException;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "UnknownConnectionError{httpStatusCode=" + this.f366502d + ", realException=" + this.f366503e + '}';
    }
}
