package tj0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f364946a;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f364947b = null;

    public d(byte[] bArr) {
        this.f364946a = bArr;
    }

    @Override // tj0.i
    public InputStream b() {
        if (this.f364947b == null) {
            this.f364947b = new ByteArrayInputStream(this.f364946a);
        }
        return this.f364947b;
    }

    @Override // tj0.g
    public void close() throws IOException {
        InputStream inputStream = this.f364947b;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
