package tj0;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f364948a;

    public e(InputStream inputStream) {
        this.f364948a = inputStream;
    }

    @Override // tj0.i
    public InputStream b() {
        return this.f364948a;
    }

    @Override // tj0.g
    public void close() throws IOException {
        InputStream inputStream = this.f364948a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
