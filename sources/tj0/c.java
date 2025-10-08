package tj0;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f364945a;

    public c(InputStream inputStream) {
        this.f364945a = inputStream;
    }

    @Override // tj0.h
    public byte[] a() {
        try {
            return new byte[this.f364945a.available()];
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // tj0.g
    public void close() throws IOException {
        InputStream inputStream = this.f364945a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
