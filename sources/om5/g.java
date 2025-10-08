package om5;

import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class g extends FilterInputStream {

    /* renamed from: d */
    public final /* synthetic */ h f321066d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, InputStream inputStream) {
        super(inputStream);
        this.f321066d = hVar;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h hVar = this.f321066d;
        try {
            super.close();
        } finally {
            hVar.f321067f.delete();
        }
    }
}
