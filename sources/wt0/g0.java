package wt0;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;

/* loaded from: classes8.dex */
public class g0 extends BufferedInputStream {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f417025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(InputStream inputStream, zc1.e0 e0Var) {
        super(inputStream);
        this.f417025d = e0Var;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } finally {
            URLConnection uRLConnection = (URLConnection) this.f417025d.f443487a;
            int i16 = wm5.d.f393989a;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
        }
    }
}
