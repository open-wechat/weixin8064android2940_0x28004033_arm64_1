package r7;

import java.io.IOException;
import java.io.Writer;

/* loaded from: classes11.dex */
public class q extends Writer {

    /* renamed from: d, reason: collision with root package name */
    public final Writer f342927d;

    /* renamed from: e, reason: collision with root package name */
    public final char[] f342928e;

    /* renamed from: f, reason: collision with root package name */
    public int f342929f = 0;

    public q(Writer writer, int i16) {
        this.f342927d = writer;
        this.f342928e = new char[i16];
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.f342927d.write(this.f342928e, 0, this.f342929f);
        this.f342929f = 0;
    }

    @Override // java.io.Writer
    public void write(int i16) throws IOException {
        int i17 = this.f342929f;
        char[] cArr = this.f342928e;
        if (i17 > cArr.length - 1) {
            flush();
        }
        int i18 = this.f342929f;
        this.f342929f = i18 + 1;
        cArr[i18] = (char) i16;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) throws IOException {
        int i18 = this.f342929f;
        char[] cArr2 = this.f342928e;
        if (i18 > cArr2.length - i17) {
            flush();
            if (i17 > cArr2.length) {
                this.f342927d.write(cArr, i16, i17);
                return;
            }
        }
        System.arraycopy(cArr, i16, cArr2, this.f342929f, i17);
        this.f342929f += i17;
    }

    @Override // java.io.Writer
    public void write(String str, int i16, int i17) throws IOException {
        int i18 = this.f342929f;
        char[] cArr = this.f342928e;
        if (i18 > cArr.length - i17) {
            flush();
            if (i17 > cArr.length) {
                this.f342927d.write(str, i16, i17);
                return;
            }
        }
        str.getChars(i16, i16 + i17, cArr, this.f342929f);
        this.f342929f += i17;
    }
}
