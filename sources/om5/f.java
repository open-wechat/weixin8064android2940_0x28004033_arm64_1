package om5;

import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public abstract class f extends FilterOutputStream {

    /* renamed from: d, reason: collision with root package name */
    public InputStream f321064d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f321065e;

    public f(OutputStream outputStream) {
        super(outputStream);
        this.f321065e = new Object();
    }

    public InputStream a() {
        synchronized (this.f321065e) {
            if (this.f321064d == null) {
                this.f321064d = b();
            }
        }
        return this.f321064d;
    }

    public abstract InputStream b();
}
