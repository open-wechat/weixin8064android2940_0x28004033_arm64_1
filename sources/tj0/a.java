package tj0;

import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class a implements h, i {

    /* renamed from: a, reason: collision with root package name */
    public final String f364942a;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f364943b = null;

    public a(String str) {
        this.f364942a = str;
    }

    @Override // tj0.h
    public byte[] a() throws IOException {
        byte[] bArr = null;
        try {
            InputStream inputStreamF = w6.F(this.f364942a);
            this.f364943b = inputStreamF;
            bArr = new byte[inputStreamF.available()];
            this.f364943b.read(bArr);
            return bArr;
        } catch (Exception unused) {
            return bArr;
        }
    }

    @Override // tj0.i
    public InputStream b() {
        try {
            InputStream inputStreamF = w6.F(this.f364942a);
            this.f364943b = inputStreamF;
            return inputStreamF;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // tj0.g
    public void close() throws IOException {
        InputStream inputStream = this.f364943b;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
